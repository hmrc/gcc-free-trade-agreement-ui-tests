/*
 * Copyright 2026 HM Revenue & Customs
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package uk.gov.hmrc.ui.specs

import uk.gov.hmrc.ui.pages._
import support.BaseSpec

class SearchSpec extends BaseSpec {
    
    private val strPODActive: String = "POD111111000000"
    private val strPODInactive: String = "POD222222000000"
    private val strPODNoHistory: String = "POD333333000000"
    private val strPODInvalid: String = "POD444444000000"

    // Preset Tests

    def setupAndSearchForPOD(pod: String): Unit = {
        Given("the common setup is performed, and the user is on the search page.")
        performCommonSetup(SearchPage.pageUrlFull)
        SearchPage.assertUrlFull()
        SearchPage.assertPageTitleFull()

        When(s"the user enters a POD number ($pod) and clicks to search.")
        SearchPage.clearAndSendKeys(pod)
        SearchPage.continue()
    }

    def checkDetailsPage(pod: String): Unit = {
        Then("the user should be taken to the exporter details page.")
        DetailsPage.assertUrlFull(pod)
        DetailsPage.assertPageTitleFull(pod)
    }

    def checkLinkToSearch(): Unit = {
        And("when clicking the link to search again.")
        SearchPage.clickLink()

        Then("the user should be returned to the search page.")
        SearchPage.assertUrlFull()
        SearchPage.assertPageTitleFull()
    }

    // Feature & Scenarios
    
    Feature("An enroled user can search POD numbers and receive all result-types.") {
        Scenario("POD number is active.") {
            setupAndSearchForPOD(strPODActive)
            checkDetailsPage(strPODActive)
            checkLinkToSearch()
        }

        Scenario("POD number is inactive") {
            setupAndSearchForPOD(strPODInactive)
            checkDetailsPage(strPODInactive)
            checkLinkToSearch()
        }

        Scenario("POD number has no history.") {
            setupAndSearchForPOD(strPODNoHistory)
            checkDetailsPage(strPODNoHistory)
            checkLinkToSearch()
        }
        
        Scenario("POD number is invalid.") {
            setupAndSearchForPOD(strPODInvalid)

            Then("the user should be taken to the not found page.")
            NotFoundPage.assertUrlFull(strPODInvalid)
            NotFoundPage.assertPageTitleFull()

            checkLinkToSearch()
        }
    }
}