package com.igot.cb.common.util;

import com.igot.cb.common.model.SBApiResponse;
import com.igot.cb.common.model.SunbirdApiRespParam;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ProjectUtilTest {

    @Test
    void testCreateDefaultResponse() {
        String api = "testApi";
        SBApiResponse response = ProjectUtil.createDefaultResponse(api);

        assertNotNull(response);
        assertEquals(api, response.getId());
        assertEquals(Constants.API_VERSION_1, response.getVer());
        assertNotNull(response.getParams());
        assertEquals(Constants.SUCCESS, response.getParams().getStatus());
        assertEquals(HttpStatus.OK, response.getResponseCode());
        assertNotNull(response.getTs());
    }

    @Test
    void testUpdateErrorDetails() {
        SBApiResponse response = new SBApiResponse();
        response.setParams(new SunbirdApiRespParam("id"));
        String errMsg = "Some error";
        HttpStatus status = HttpStatus.BAD_REQUEST;

        ProjectUtil.updateErrorDetails(response, errMsg, status);

        assertEquals(Constants.FAILED, response.getParams().getStatus());
        assertEquals(errMsg, response.getParams().getErrmsg());
        assertEquals(status, response.getResponseCode());
    }
    @Test
    void testToAttemptCount() {
        assertEquals(3, ProjectUtil.toAttemptCount(3));
        assertEquals(3, ProjectUtil.toAttemptCount(3L));
        assertEquals(3, ProjectUtil.toAttemptCount(3.0));
        assertEquals(3, ProjectUtil.toAttemptCount(" 3 "));
        assertEquals(0, ProjectUtil.toAttemptCount("0"));
        assertNull(ProjectUtil.toAttemptCount(null));
        assertNull(ProjectUtil.toAttemptCount(""));
        assertNull(ProjectUtil.toAttemptCount("three"));
        assertNull(ProjectUtil.toAttemptCount(List.of(3)));
    }
}
