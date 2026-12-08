/*
 * SPDX-FileCopyrightText: The LineageOS Project
 * SPDX-License-Identifier: Apache-2.0
 */

package com.android.internal.telephony.metrics;

/** The platform removed this class, MediaTek IMS still logs to it. */
public class TelephonyMetrics {
    private static final TelephonyMetrics sInstance = new TelephonyMetrics();

    public static TelephonyMetrics getInstance() {
        return sInstance;
    }

    public void writeOnRilSolicitedResponse(int phoneId, int serial, int error, int request,
            Object ret) {}

    public void writeOnRilTimeoutResponse(int phoneId, int serial, int request) {}

    public void writeRilAnswer(int phoneId, int serial) {}

    public void writeRilSendSms(int phoneId, int serial, int tech, int format, long messageId) {}
}
