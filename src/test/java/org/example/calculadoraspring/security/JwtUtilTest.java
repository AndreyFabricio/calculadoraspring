package org.example.calculadoraspring.security;

import io.jsonwebtoken.Claims;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class JwtUtilTest {

    private JwtUtil jwtUtil;

    @BeforeEach
    void setUp() {
        jwtUtil = new JwtUtil();
        ReflectionTestUtils.setField(jwtUtil, "secret", "segredo-teste-1234567890-abcdefghijklmnop");
        ReflectionTestUtils.setField(jwtUtil, "expiracaoMinutos", 10L);
    }

    @Test
    void geraTokenComClaimsDeUsuarioESenha() {
        String token = jwtUtil.generateToken("user", "senha");

        Claims claims = jwtUtil.parseToken(token);

        assertEquals("user", claims.getSubject());
        assertEquals("user", claims.get("usuario"));
        assertEquals("senha", claims.get("senha"));
    }

    @Test
    void tokenPossuiDataDeExpiracaoFutura() {
        String token = jwtUtil.generateToken("user", "senha");

        Claims claims = jwtUtil.parseToken(token);

        Date expiracao = claims.getExpiration();
        assertNotNull(expiracao);
        assertTrue(expiracao.after(new Date()));
    }

    @Test
    void tokenPossuiDataDeEmissao() {
        String token = jwtUtil.generateToken("user", "senha");

        Claims claims = jwtUtil.parseToken(token);

        assertNotNull(claims.getIssuedAt());
    }

    @Test
    void parseTokenInvalidoLancaExcecao() {
        assertThrows(Exception.class, () -> jwtUtil.parseToken("token-invalido"));
    }

    @Test
    void getExpiracaoMinutos() {
        assertEquals(10L, jwtUtil.getExpiracaoMinutos());
    }
}
