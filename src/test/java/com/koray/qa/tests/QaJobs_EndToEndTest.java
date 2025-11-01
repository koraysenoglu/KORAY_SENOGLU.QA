package com.koray.qa.tests;

import com.koray.qa.core.BaseTest;
import com.koray.qa.pages.OpenPositionsPage;
import com.koray.qa.pages.QualityAssurancePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class QaJobs_EndToEndTest extends BaseTest {

    private static final String EXPECTED_HREF =
            "https://jobs.lever.co/useinsider/774658ce-0d6e-4b07-a69b-4629fa11d6f3";

    @Test(description = "See all QA Jobs > Do necessary filters > check redirection")
    public void runSingleFlow() {

        new QualityAssurancePage(getDriver())
                .open()
                .clickSeeAllQaJobs();

        // Open Positions sayfasındaki tüm adımlar tek akışta:
        OpenPositionsPage op = new OpenPositionsPage(getDriver())
                .waitInitialLoad15s()
                .openDepartmentDropdown()
                .pickDepartmentQualityAssurance()
                .openLocationDropdown()
                .wait2s()
                .scrollToIstanbulOption()
                .pickIstanbulTurkiye()
                .hoverOverJobTitle()
                .wait5s();

        boolean exists = op.isSpecificJobCardPresent();
        Assert.assertTrue(exists, "Beklenen job kartı bulunamadı: 'Software Quality Assurance Engineer (Remote)'");

        op.wait3s().clickSpecificViewRole();

        Assert.assertTrue(
                op.switchedToLeverAndUrlMatches(EXPECTED_HREF),
                "View Role tıklandı fakat beklenen Lever URL'ine yönlendirilmedi: " + EXPECTED_HREF
        );
    }
}
