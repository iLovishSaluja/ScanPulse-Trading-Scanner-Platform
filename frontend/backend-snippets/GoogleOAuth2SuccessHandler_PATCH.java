// ============================================================================
// PATCH for: src/main/java/com/lovish/tradingscanner/oauth/GoogleOAuth2SuccessHandler.java
//
// WHY: your current handler writes the AuthResponseDto as raw JSON straight into
// the HTTP response. That works for Postman, but a browser doing a full-page
// OAuth redirect can't "read" a JSON body and hand it to your React app -
// the user would just see plain JSON text on screen.
//
// FIX: redirect the browser back to the frontend's /oauth/callback route with
// the token, refreshToken, username and email as query params. The frontend's
// OAuthCallbackPage.jsx already expects exactly this.
//
// Only the two blocks below need to change - everything else in the file
// (imports, constructor, generateUniqueUsername) stays the same.
// ============================================================================

// 1) Add near the top of the class:
private static final String FRONTEND_URL = "http://localhost:5173"; // move to application.properties in production

// 2) Replace the "Existing LOCAL account" conflict block with a redirect instead of a raw JSON error:
else if (user.getAuthProvider() == AuthProvider.LOCAL) {

    String redirectUrl = FRONTEND_URL + "/oauth/callback?message=" +
            java.net.URLEncoder.encode(
                    "An account with this email already exists. Please login using email and password.",
                    java.nio.charset.StandardCharsets.UTF_8);

    response.sendRedirect(redirectUrl);
    return;
}

// 3) Replace the final "Return JSON response" block with a redirect carrying the tokens:
String redirectUrl = FRONTEND_URL + "/oauth/callback"
        + "?token=" + java.net.URLEncoder.encode(accessToken, java.nio.charset.StandardCharsets.UTF_8)
        + "&refreshToken=" + java.net.URLEncoder.encode(refreshToken, java.nio.charset.StandardCharsets.UTF_8)
        + "&username=" + java.net.URLEncoder.encode(user.getUsername(), java.nio.charset.StandardCharsets.UTF_8)
        + "&email=" + java.net.URLEncoder.encode(user.getEmail(), java.nio.charset.StandardCharsets.UTF_8);

response.sendRedirect(redirectUrl);
