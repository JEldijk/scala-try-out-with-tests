import com.example.HOFS
import org.scalatest.wordspec.AnyWordSpec
import org.scalatest.matchers.should.Matchers

class HOFSTest extends AnyWordSpec with Matchers {
  "A HOFS" when {
    val numberList = List(1, 2, 3)
    "filter" should {
      "return a list of numbers greater than 2" in {
        HOFS.filter(numberList, (x: Int) => x - 2 > 0) should be(List(3))
      }
    }
    "getFirst" should {
      "return the first element of a list" in {
        HOFS.getFirst(numberList) should be(1)
      }
    }
  }

}
