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
import support._
import support.PODDataBuilder.BuildPOD

class SearchSpec extends BaseSpec {

  private val pod: ModelPODData = BuildPOD()

  // Preset Tests

  def setupAndSearchForPOD(p: String): Unit = {
    Given("the common setup is performed, and the user is on the search page.")
    performCommonSetup(SearchPage.pageUrlFull)
    SearchPage.assertUrlFull()
    SearchPage.assertPageTitleFull()

    When(s"the user enters a POD number ($p) and clicks to search.")
    SearchPage.clearAndSendKeys(p)
    SearchPage.continue()
  }

  def checkDetailsPage(p: String): Unit = {
    Then("the user should be taken to the exporter details page.")
    DetailsPage.assertUrlFull(p)
    DetailsPage.assertPageTitleFull(p)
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
      setupAndSearchForPOD(pod.podActive)
      checkDetailsPage(pod.podActive)
      checkLinkToSearch()
    }

    Scenario("POD number is inactive") {
      setupAndSearchForPOD(pod.podInactive)
      checkDetailsPage(pod.podInactive)
      checkLinkToSearch()
    }

    Scenario("POD number has no history.") {
      setupAndSearchForPOD(pod.podNoHistory)
      checkDetailsPage(pod.podNoHistory)
      checkLinkToSearch()
    }

    Scenario("POD number is invalid.") {
      setupAndSearchForPOD(pod.podInvalid)

      Then("the user should be taken to the not found page.")
      NotFoundPage.assertUrlFull(pod.podInvalid)
      NotFoundPage.assertPageTitleFull()

      checkLinkToSearch()
    }
  }
}
