
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
@main
def main(name: String): Unit = {
  println(s"Hello, $name")

  val paths = os.list(os.pwd)
  println(paths.length)
}
