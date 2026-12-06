import com.raquo.laminar.api.L.*
import com.raquo.laminar.nodes.ReactiveHtmlElement
import org.scalajs.dom.HTMLDivElement

def BookBanner( id: String,
                title: String, 
                description: String,
                buttons: Modifier[ReactiveHtmlElement[HTMLDivElement]]*,
              ) = div(
  div(
    div(cls := Seq("cover")),
    div(
      Fh2(title),
      Fp1(description)
    )
  ),
  div(
    buttons,
    cls := Seq("buttons")
  ),
  idAttr := id,
  cls := Seq("book-banner")
)

def ContentWorks = div(
  Fh1("Works"),
  div(
    BookBanner(
      "banner-a", 
      "Book A", 
      "Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod tempor incididunt ut labore et dolore magna aliqua. Ut enim ad minim veniam, quis nostrud exercitation ullamco laboris nisi ut aliquip ex ea commodo consequat. Duis aute irure dolor in reprehenderit in voluptate velit esse cillum dolore eu fugiat nulla pariatur. Excepteur sint occaecat cupidatat non proident, sunt in culpa qui officia deserunt mollit anim id est laborum.",
      Button("", "Kindle", () => println("Hello")),
      Button("", "Google Play", () => println("Hello")),
      Button("", "Substack", () => println("Hello"))
    ),
    BookBanner(
      "banner-b", 
      "Book B", 
      "Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod tempor incididunt ut labore et dolore magna aliqua. Ut enim ad minim veniam, quis nostrud exercitation ullamco laboris nisi ut aliquip ex ea commodo consequat. Duis aute irure dolor in reprehenderit in voluptate velit esse cillum dolore eu fugiat nulla pariatur. Excepteur sint occaecat cupidatat non proident, sunt in culpa qui officia deserunt mollit anim id est laborum. Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod tempor incididunt ut labore et dolore magna aliqua. Ut enim ad minim veniam, quis nostrud exercitation ullamco laboris nisi ut aliquip ex ea commodo consequat. Duis aute irure dolor in reprehenderit in voluptate velit esse cillum dolore eu fugiat nulla pariatur. Excepteur sint occaecat cupidatat non proident, sunt in culpa qui officia deserunt mollit anim id est laborum.",
      Button("", "Kindle", () => println("Hello")),
      Button("", "Google Play", () => println("Hello")),
      Button("", "Substack", () => println("Hello"))
    ),
    BookBanner(
      "banner-c", 
      "Book C", 
      "Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod tempor incididunt ut labore et dolore magna aliqua. Ut enim ad minim veniam, quis nostrud exercitation ullamco laboris nisi ut aliquip ex ea commodo consequat. Duis aute irure dolor in reprehenderit in voluptate velit esse cillum dolore eu fugiat nulla pariatur. Excepteur sint occaecat cupidatat non proident, sunt in culpa qui officia deserunt mollit anim id est laborum.",
      Button("", "Kindle", () => println("Hello")),
      Button("", "Google Play", () => println("Hello")),
      Button("", "Substack", () => println("Hello"))
    ),
    cls := Seq("flex")
  ),
  idAttr := "works"
)