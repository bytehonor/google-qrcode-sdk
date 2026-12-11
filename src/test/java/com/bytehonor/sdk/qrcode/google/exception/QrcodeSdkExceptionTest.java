package com.bytehonor.sdk.qrcode.google.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class QrcodeSdkExceptionTest {

    @Test
    public void testGetCode() {
        QrcodeSdkException se = new QrcodeSdkException("test");

        assertTrue(se != null);
    }

}
