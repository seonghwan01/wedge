package com.wedge.report.application;

import com.wedge.project.application.ProjectAccessService;
import java.util.Arrays;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ReportAccessGuard {
    private final ProjectAccessService projectAccessService;
    private final ReportProperties reportProperties;
    private final Environment environment;

    public void ensureProjectAccessible(UUID projectId, UUID userId) {
        if (reportProperties.isProjectAccessCheckEnabled() || !isDevProfileActive()) {
            projectAccessService.ensureProjectAccessible(projectId, userId);
        }
    }

    private boolean isDevProfileActive() {
        return Arrays.asList(environment.getActiveProfiles()).contains("dev");
    }
}
