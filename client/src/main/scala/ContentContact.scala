import com.raquo.laminar.api.L.*

def ContentContact = div(
  Fh1("Contact"),
  Fp1("Maaziah Whitespire"),
  Fp2("email.address@domain.com"),
  div(
    Button("", "Substack"),
    Button("", "Facebook"),
    Button("", "Twitter / X"),
    cls := Seq("buttons")
  ),
  idAttr := "contact"
)
