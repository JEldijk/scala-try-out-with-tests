import com.example.HOFS
import org.scalatest.wordspec.AnyWordSpec
import org.scalatest.matchers.should.Matchers
import scala.collection.immutable

class PatternTest extends AnyWordSpec with Matchers {
  "A List" when {
    val numberList = List(1, 2, 3)
    "finite numbers" should {
      "return head and next" in {
        numberList match {
          case head :: next => {
            head should be(1)
            next should be(List(2, 3))
          }
          case immutable.Nil => fail("List is empty")
        }
      }
    }
  }
}
