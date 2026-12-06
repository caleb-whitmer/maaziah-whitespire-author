import com.raquo.laminar.api.L.*
import com.raquo.laminar.nodes.ReactiveHtmlElement
import org.scalajs.dom.HTMLDivElement

def Fh1(content: Modifier[ReactiveHtmlElement[HTMLDivElement]]*) = div(
  div(content),
  cls := Seq("f-h1")
)

def Fh2(content: Modifier[ReactiveHtmlElement[HTMLDivElement]]*) = div(
  content,
  cls := Seq("f-h2")
)

def Fp1(content: Modifier[ReactiveHtmlElement[HTMLDivElement]]*) = div(
  content,
  cls := Seq("f-p1")
)

def Fp2(content: Modifier[ReactiveHtmlElement[HTMLDivElement]]*) = div(
  content,
  cls := Seq("f-p2")
)