/*
 * Copyright 2024 HM Revenue & Customs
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

import scala.util.Random

case class ModelEnrolmentsData(
  // TO-DO: Update 'enrolmentKey' with enrolment when implemented.
  enrolmentKey: String = "FUS",
  // TO-DO: Update 'identifierName' with enrolment when implemented.
  identifierName: String = "ROH",
  identifierValue: String
)

case class ModelPODData() {
  private val rnd: String = f"${Random.nextInt(1000000)}%06d"
  val podActive: String = s"POD111111${rnd}"
  val podInactive: String = s"POD222222${rnd}"
  val podNoHistory: String = s"POD333333${rnd}"
  val podInvalid: String = s"POD444444${rnd}"
  
}