package com.example

import scala.util.Failure
import scala.util.Success
import scala.util.Try

class ExceptionsTest
    extends org.scalatest.funsuite.AnyFunSuite
    with org.scalatest.matchers.should.Matchers {
  test("ExceptionsTest.divide") {
    assert(4 / 2 === 2)
  }

  test("ExceptionsTest.divide by zero") {
    assertThrows[ArithmeticException] {
      4 / 0
    }
  }
  test("ExceptionsTest.divide by zero with message") {
    val exception = intercept[ArithmeticException] {
      4 / 0
    }
    assert(exception.getMessage === "/ by zero")

  }
  test("Try") {
    val result = Try(4 / 2)
    assert(result === Success(2))
    val result2 = Try(4 / 0)
    assert(result2.isFailure)
  }

  test("return explicit succes and failure right left") {
    def divide(a: Int, b: Int): Either[String, Int] = {
      if (b == 0) Left("Division by zero")
      else Right(a / b)
    }

    val result = divide(4, 2)
    assert(result === Right(2))

    val result2 = divide(4, 0)
    result2 match {
      case Left(value) => println(s"Error: $value")
      case Right(value) => {
        println(s"Result: $value")
        assert(result2 === Left("Division by zero"))
      }
    }

  }

  test("Try harder") {
    def divide(a: Int, b: Int): Try[Int] = Try(a / b)

    val result = for {
      res1 <- divide(10, 2)
      res2 <- divide(res1, 2)
      res3 <- divide(res2, 0)
    } yield res3

    result match {
      case Success(value)     => println(s"Result is: $value")
      case Failure(exception) => println(s"Caught an exception: $exception")
    }

    print(s"Result: $result")
    assert(result.isFailure)
  }
}
