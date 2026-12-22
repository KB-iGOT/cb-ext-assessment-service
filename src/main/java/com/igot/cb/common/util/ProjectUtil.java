package com.igot.cb.common.util;


import com.igot.cb.common.model.SBApiResponse;
import com.igot.cb.common.model.SunbirdApiRespParam;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;
import java.util.*;

public class ProjectUtil {

    private ProjectUtil() {
    }

    public static SBApiResponse createDefaultResponse(String api) {
        SBApiResponse response = new SBApiResponse();
        response.setId(api);
        response.setVer(Constants.API_VERSION_1);
        response.setParams(new SunbirdApiRespParam(UUID.randomUUID().toString()));
        response.getParams().setStatus(Constants.SUCCESS);
        response.setResponseCode(HttpStatus.OK);
        response.setTs(LocalDateTime.now().toString());
        return response;
    }

    public static void updateErrorDetails(SBApiResponse response, String errMsg, HttpStatus responseCode) {
        response.getParams().setStatus(Constants.FAILED);
        response.getParams().setErrmsg(errMsg);
        response.setResponseCode(responseCode);
    }


    private static final Logger logger = LoggerFactory.getLogger(ProjectUtil.class);

    /**
     * Reads an attempt count (e.g. maxAssessmentRetakeAttempts) stored as a number or a numeric string.
     *
     * @param value the value from the assessment hierarchy
     * @return the count, or null when it is missing or not a whole number (the caller then uses its default)
     */
    public static Integer toAttemptCount(Object value) {
        if (value instanceof Number number) {
            return number.intValue();
        }
        if (value instanceof String text && !text.isBlank()) {
            try {
                return Integer.parseInt(text.trim());
            } catch (NumberFormatException e) {
                logger.warn("Ignoring attempt count that is not a whole number: {}", text);
            }
        }
        return null;
    }
}
