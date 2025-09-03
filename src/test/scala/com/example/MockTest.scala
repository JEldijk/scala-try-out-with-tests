import org.scalatest.wordspec.AnyWordSpec
import org.scalatest.matchers.should.Matchers
import org.scalamock.scalatest.MockFactory

class MockSpec extends AnyWordSpec with Matchers with MockFactory {
  "A Foo" when {
    "calling Bar's method" should {
      "return the mocked value" in {
        val mockBar = mock[Bar]
        val foo = new Foo(mockBar)

        (mockBar.someMethod _).expects().onCall(() => "mocked!")

        foo.callBar() should equal("mocked!")
      }
    }
  }
}

trait Bar {
  def someMethod(): String
}

case class Foo(bar: Bar) {
  def callBar(): String = bar.someMethod()
}
