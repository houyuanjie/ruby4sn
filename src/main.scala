import scala.scalanative.unsafe.*
import scala.scalanative.libc as c

import ruby.*

@main def main(): Unit =
  println(s"Qnil = ${Qnil}")
  println(s"Qfalse = ${Qfalse}")
  println(s"Qtrue = ${Qtrue}")

  println(s"test nil: ${RB_TEST(Qnil)}")
  println(s"test false: ${RB_TEST(Qfalse)}")
  println(s"test true: ${RB_TEST(Qtrue)}")

  println(s"42 = ${RB_NUM2INT(RB_INT2NUM(42))}")
  println(s"3.14 = ${rb_float_value(rb_float_new(3.14))}")
  println(s"2.71 = ${NUM2DBL(DBL2NUM(2.71))}")

  val z = Zone.open()
  given Zone = z

  ruby_init()

  println("str = 'hello'")
  val cstr = toCString("hello")

  val str = rb_str_new(cstr, 5)
  val len = RSTRING_LEN(str)
  println(s"len = ${len}")

  val scalaStr = fromCString(StringValueCStr(str))
  println(s"""ruby str 'hello' -> scala str "$scalaStr" (len=$len)""")

  // append
  val world = rb_str_new_cstr(c" world")
  val appended = rb_str_append(str, world)
  println(s"appended = '${fromCString(StringValueCStr(appended))}'")

  // cat
  val bang = rb_str_cat_cstr(appended, c" !")
  println(s"cated = '${fromCString(StringValueCStr(bang))}'")

  ruby_cleanup(0)
