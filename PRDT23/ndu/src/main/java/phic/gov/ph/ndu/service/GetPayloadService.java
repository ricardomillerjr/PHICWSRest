package phic.gov.ph.ndu.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import phic.gov.ph.ndu.dto.GetPayload;
import java.util.Base64;
import java.util.logging.Level;
import java.util.logging.Logger;

@Service
public class GetPayloadService {

    private static final Logger logger = Logger.getLogger(GetPayloadService.class.getName());

    private final WebClient uaamsWebClient;
    private final WebClient bpsWebClient;
    private final ObjectMapper objectMapper;

    public GetPayloadService(WebClient.Builder webClientBuilder, ObjectMapper objectMapper,
                             @Value("${uaams.base-url}") String uaamsBaseUrl,
                             @Value("${bps.base-url}") String bpsBaseUrl) {
        this.uaamsWebClient = webClientBuilder.baseUrl(uaamsBaseUrl).build();
        this.bpsWebClient = webClientBuilder.baseUrl(bpsBaseUrl).build();
        this.objectMapper = objectMapper;
    }

    public GetPayload fetchPayload(String token) {
        GetPayload payload = tryUaamsPayload(token);
        if (payload != null && payload.getUserid() != null && !payload.getUserid().isEmpty()
                && !payload.getUserid().contains("NullPointerException")) {
            return payload;
        }

        payload = tryBpsPayload(token);
        if (payload != null && payload.getUserid() != null) {
            return payload;
        }

        logger.log(Level.WARNING, "Failed to extract payload from token");
        return null;
    }

    private GetPayload tryUaamsPayload(String token) {
        try {
            JsonNode root = uaamsWebClient.post()
                    .uri("/GetTokenPayload")
                    .header("Content-Type", "text/plain")
                    .bodyValue(token)
                    .retrieve()
                    .bodyToMono(JsonNode.class)
                    .block();

            if (root == null || !root.path("success").asBoolean(false)) {
                return null;
            }

            String resultJson = root.path("result").asText(null);
            if (resultJson == null) {
                return null;
            }

            JsonNode result = objectMapper.readTree(resultJson);
            String userid = result.path("userid").asText(null);

            if (userid == null || userid.contains("NullPointerException")) {
                return null;
            }

            GetPayload payload = new GetPayload();
            payload.setUserid(userid);
            payload.setPassword(result.path("password").asText(null));
            payload.setSystemapplication(result.path("systemapplication").asText(null));
            return payload;

        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error fetching UAAMS payload", e);
            return null;
        }
    }

    private GetPayload tryBpsPayload(String token) {
        try {
            JsonNode root = bpsWebClient.post()
                    .uri("/BPS/AuthenticateUser")
                    .header("Content-Type", "application/json")
                    .bodyValue("{\"sessionid\":\"" + token + "\"}")
                    .retrieve()
                    .bodyToMono(JsonNode.class)
                    .block();

            if (root == null || !root.path("success").asBoolean(false)) {
                return tryDecodeJwtPayload(token);
            }

            String resultJson = root.path("result").asText(null);
            if (resultJson == null) {
                return tryDecodeJwtPayload(token);
            }

            JsonNode result = objectMapper.readTree(resultJson);
            String userid = result.path("userid").asText(null);

            if (userid == null || userid.isEmpty()) {
                return tryDecodeJwtPayload(token);
            }

            GetPayload payload = new GetPayload();
            payload.setUserid(userid);
            payload.setPassword(result.path("userpasswd").asText(null));
            payload.setSystemapplication("BPS");
            return payload;

        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error fetching BPS payload", e);
            return tryDecodeJwtPayload(token);
        }
    }

    private GetPayload tryDecodeJwtPayload(String token) {
        try {
            String[] parts = token.split("\\.");
            if (parts.length < 2) {
                return null;
            }

            String payloadJson = new String(Base64.getUrlDecoder().decode(parts[1]));
            JsonNode payload = objectMapper.readTree(payloadJson);

            String userid = payload.path("userid").asText(null);
            if (userid == null || userid.isEmpty()) {
                userid = payload.path("Code2").asText(null);
            }
            if (userid == null || userid.isEmpty()) {
                userid = payload.path("Code1").asText(null);
            }

            if (userid != null && !userid.isEmpty()) {
                GetPayload result = new GetPayload();
                result.setUserid(userid);
                result.setSystemapplication(payload.path("systemapplication").asText("BPS"));
                return result;
            }

            return null;
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error decoding JWT payload", e);
            return null;
        }
    }
}
