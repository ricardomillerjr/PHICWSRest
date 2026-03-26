package phic.gov.ph.ndu.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import phic.gov.ph.ndu.dto.*;
import phic.gov.ph.ndu.service.ClaimsDeletionService;
import phic.gov.ph.ndu.service.GenerateTokenService;
import phic.gov.ph.ndu.service.TokenValidator;

@RestController
@RequestMapping("/Claims")
@RequiredArgsConstructor
public class ClaimsController {

    private final ClaimsDeletionService deletionService;
    private final GenerateTokenService generateTokenService;
    private final TokenValidator tokenValidator;

    @PostMapping("/TagAsDeleted")
    public ResponseEntity<?> deleteUnpaid(
            @RequestHeader("Token") String token,
            @RequestBody ClaimDeleteRequest req) {

        ResponseEntity<?> authError = validateToken(token);
        if (authError != null) return authError;

        String result = deletionService.TagAsDeleted(req.getSeries(), req.getLhio());

        if (result != null && result.startsWith("DB Error")) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ErrorDebugResponse(result, null, null, token));
        }

        return ResponseEntity.ok(new MethodResult(result));
    }

    @PostMapping("/RestoreUnpaidClaim")
    public ResponseEntity<?> restoreUnpaid(
            @RequestHeader("Token") String token,
            @RequestBody ClaimDeleteRequest req) {

        ResponseEntity<?> authError = validateToken(token);
        if (authError != null) return authError;

        String result = deletionService.RestoreUnpaidClaim(req.getSeries(), req.getLhio());

        if (result != null && result.startsWith("DB Error")) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ErrorDebugResponse(result, null, null, token));
        }

        return ResponseEntity.ok(new MethodResult(result));
    }

    @PostMapping("/DeletePaidClaim")
    public ResponseEntity<?> deletePaid(
            @RequestHeader("Token") String token,
            @RequestBody ClaimDeleteRequest req) {

        ResponseEntity<?> authError = validateToken(token);
        if (authError != null) return authError;

        String result = deletionService.DeletePaidClaim(req.getSeries(), req.getLhio());

        if (result != null && result.startsWith("DB Error")) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ErrorDebugResponse(result, null, null, token));
        }

        return ResponseEntity.ok(new MethodResult(result));
    }

    @PostMapping("/RestorePaidClaim")
    public ResponseEntity<?> restorePaid(
            @RequestHeader("Token") String token,
            @RequestBody ClaimDeleteRequest req) {

        ResponseEntity<?> authError = validateToken(token);
        if (authError != null) return authError;

        String result = deletionService.RestorePaidClaim(req.getSeries(), req.getLhio());

        if (result != null && result.startsWith("DB Error")) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ErrorDebugResponse(result, null, null, token));
        }

        return ResponseEntity.ok(new MethodResult(result));
    }

    @PostMapping("/SearchForDeletion")
    public ResponseEntity<?> searchForDeletion(
            @RequestHeader("Token") String token,
            @RequestBody ClaimDeleteRequest req) {

        ResponseEntity<?> authError = validateToken(token);
        if (authError != null) return authError;

        String result = deletionService.SearchForDeletion(req.getSeries(), req.getLhio());

        if (result != null && result.startsWith("DB Error")) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ErrorDebugResponse(result, null, null, token));
        }

        return ResponseEntity.ok(new MethodResult(result));
    }

    @PostMapping("/RequestForDeletion")
    public ResponseEntity<?> requestForDeletion(
            @RequestHeader("Token") String token,
            @RequestBody ClaimDeleteRequest req) {

        ResponseEntity<?> authError = validateToken(token);
        if (authError != null) return authError;

        String result = deletionService.RequestForDeletion(req.getSeries(), req.getUserid(), req.getLhio());

        if (result != null && result.startsWith("DB Error")) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ErrorDebugResponse(result, null, null, token));
        }

        return ResponseEntity.ok(new MethodResult(result));
    }

    @PostMapping("/LogRoute")
    public ResponseEntity<?> logRoute(
            @RequestHeader("Token") String token,
            @RequestBody ClaimDeleteRequest req) {

        ResponseEntity<?> authError = validateToken(token);
        if (authError != null) return authError;

        String result = deletionService.LogRoute(req.getSeries(), req.getProcessLhio(), req.getLhio());

        if (result != null && result.startsWith("DB Error")) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ErrorDebugResponse(result, null, null, token));
        }

        return ResponseEntity.ok(new MethodResult(result));
    }

    @PostMapping("/GenerateToken")
    public ResponseEntity<GenerateTokenResponse> generateToken(@RequestBody GenerateTokenRequest req) {
        GenerateTokenResponse result = generateTokenService.generateToken(
                req.getUsername(),
                req.getPassword(),
                req.getSystemapplication()
        );
        if (result.isSuccess()) {
            return ResponseEntity.ok(result);
        }
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(result);
    }

    @PostMapping("/vtoken")
    public ResponseEntity<TokenValidationResult> validatedToken(@RequestBody String token) {
        boolean isValid = tokenValidator.isTokenValid(token);
        if (!isValid) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new TokenValidationResult(false, "Invalid token"));
        }
        return ResponseEntity.ok(new TokenValidationResult(true, "Token is valid"));
    }

    @GetMapping("/SearchForDeletion/{series}/{lhio}")
    public ResponseEntity<?> searchForDeletionGet(
            @RequestHeader("Token") String token,
            @PathVariable String series,
            @PathVariable String lhio) {

        ResponseEntity<?> authError = validateToken(token);
        if (authError != null) return authError;

        String result = deletionService.SearchForDeletion(series, lhio);

        if (result != null && result.startsWith("DB Error")) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ErrorDebugResponse(result, null, null, token));
        }

        return ResponseEntity.ok(new MethodResult(result));
    }

    @GetMapping("/ServerTime")
    public ResponseEntity<MethodResult> getServerTime() {
        String currentTime = java.time.LocalDateTime.now().toString();
        return ResponseEntity.ok(new MethodResult("Server is up. Current time: " + currentTime));
    }

    private ResponseEntity<?> validateToken(String token) {
        if (!tokenValidator.isTokenValid(token)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new MethodResult("Invalid or expired token"));
        }
        return null;
    }
}