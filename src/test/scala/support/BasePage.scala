/*
 * Copyright 2023 HM Revenue & Customs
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

package support

import uk.gov.hmrc.configuration.TestEnvironment
import uk.gov.hmrc.selenium.component.PageObject
import uk.gov.hmrc.selenium.webdriver.Driver

import org.openqa.selenium.{By, WebDriver}
import org.openqa.selenium.support.ui.{ExpectedConditions, FluentWait, Wait}

import java.time.Duration

abstract class BasePage(pageUrl: String, pageTitle: String) extends PageObject {

  // Values

  val baseUrl: String      = TestEnvironment.url("gcc-free-trade-agreement-frontend")
  val pageUrlFull: String  = s"$baseUrl$pageUrl"
  val serviceTitle: String =
    "Check if a UK exporter is registered for the UK-Gulf Cooperation Council Free Trade Agreement - GOV.UK"

  // Selectors

  val inpTextBox: By                         = By.cssSelector("input.govuk-input")
  val btnContinue: By                        = By.cssSelector("button.govuk-button")
  def getLink(lnk: String = pageUrl): String = s"a.govuk-link[href='/gcc-free-trade-agreement-frontend$lnk']"

  // Common Actions

  def fluentWait: Wait[WebDriver] = new FluentWait[WebDriver](Driver.instance)
    .withTimeout(Duration.ofSeconds(10))
    .pollingEvery(Duration.ofSeconds(2))

  def navigateTo(urlToGet: String = pageUrlFull): Unit = get(urlToGet)

  def clickLink(linkToClick: String = getLink()): Unit = click(By.cssSelector(linkToClick))

  def clearAndSendKeys(value: String): Unit = sendKeys(inpTextBox, value)

  def continue(): Unit = click(btnContinue)

  // Assertions

  def assertPageTitleFull(titleRegex: String = "", titleToAssert: String = pageTitle): Unit =
    val title: String =
      titleToAssert
        + (if (!titleRegex.isEmpty()) s" $titleRegex" else "")
        + s" - $serviceTitle"
    assert(getTitle.contains(title), s"Page title incorrect: \n$getTitle \nWhat was expected: \n$title \n")

  def assertUrlFull(urlRegex: String = "", urlToAssert: String = pageUrlFull): Unit =
    fluentWait.until(ExpectedConditions.urlContains(urlToAssert + urlRegex))
    assert(getCurrentUrl == (urlToAssert + urlRegex), s"Url incorrect: \n$getCurrentUrl \n")
}
