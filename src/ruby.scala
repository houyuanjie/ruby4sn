import scala.scalanative.unsafe.*

@link("ruby")
@extern
object ruby {

  opaque type VALUE = Ptr[?]

  opaque type ISeq = Ptr[?]

  // Interpreter

  @name("interop_RUBY_INIT_STACK")
  def RUBY_INIT_STACK(): Unit = extern

  @name("ruby_sysinit")
  def ruby_sysinit(argc: Ptr[CInt], argv: Ptr[Ptr[CString]]): Unit = extern

  @name("ruby_init")
  def ruby_init(): Unit = extern

  @name("ruby_init_loadpath")
  def ruby_init_loadpath(): Unit = extern

  @name("ruby_script")
  def ruby_script(name: CString): Unit = extern

  @name("ruby_set_argv")
  def ruby_set_argv(argc: CInt, argv: Ptr[CString]): Unit = extern

  @name("ruby_options")
  def ruby_options(argc: CInt, argv: Ptr[CString]): ISeq = extern

  @name("ruby_process_options")
  def ruby_process_options(argc: CInt, argv: Ptr[CString]): ISeq = extern

  @name("ruby_executable_node")
  def ruby_executable_node(iseq: ISeq, status: Ptr[CInt]): CInt = extern

  @name("ruby_run_node")
  def ruby_run_node(iseq: ISeq): CInt = extern

  @name("ruby_exec_node")
  def ruby_exec_node(iseq: ISeq): CInt = extern

  @name("ruby_finalize")
  def ruby_finalize(): Unit = extern

  @name("ruby_cleanup")
  def ruby_cleanup(ex: CInt): CInt = extern

  // Load

  @name("rb_require")
  def rb_require(feature: CString): VALUE = extern

  @name("rb_require_string")
  def rb_require_string(feature: VALUE): VALUE = extern

  @name("rb_load")
  def rb_load(path: VALUE, wrap: CInt): Unit = extern

  @name("rb_load_protect")
  def rb_load_protect(path: VALUE, wrap: CInt, state: Ptr[CInt]): Unit = extern

  // Eval

  @name("rb_eval_string")
  def rb_eval_string(str: CString): VALUE = extern

  @name("rb_eval_string_protect")
  def rb_eval_string_protect(str: CString, state: Ptr[CInt]): VALUE = extern

  // Special consts

  @name("interop_Qnil")
  def Qnil: VALUE = extern

  @name("interop_Qfalse")
  def Qfalse: VALUE = extern

  @name("interop_Qtrue")
  def Qtrue: VALUE = extern

  @name("interop_RB_TEST")
  def RB_TEST(obj: VALUE): CBool = extern

  @name("interop_RB_NIL_P")
  def RB_NIL_P(obj: VALUE): CBool = extern

  // Integer

  @name("interop_RB_INT2NUM")
  def RB_INT2NUM(n: CInt): VALUE = extern

  @name("interop_RB_NUM2INT")
  def RB_NUM2INT(obj: VALUE): CInt = extern

  // Float

  @name("interop_DBL2NUM")
  def DBL2NUM(d: CDouble): VALUE = extern

  @name("interop_NUM2DBL")
  def NUM2DBL(num: VALUE): CDouble = extern

  @name("interop_RFLOAT_VALUE")
  def RFLOAT_VALUE(num: VALUE): CDouble = extern

  @name("rb_float_value")
  def rb_float_value(float: VALUE): CDouble = extern

  @name("rb_float_new")
  def rb_float_new(d: CDouble): VALUE = extern

  // String

  @name("interop_StringValue")
  def StringValue(obj: VALUE): VALUE = extern

  @name("interop_StringValuePtr")
  def StringValuePtr(obj: VALUE): Ptr[CChar] = extern

  @name("interop_StringValueCStr")
  def StringValueCStr(obj: VALUE): CString = extern

  @name("interop_RSTRING_LEN")
  def RSTRING_LEN(str: VALUE): CLong = extern

  @name("interop_RSTRING_LENINT")
  def RSTRING_LENINT(str: VALUE): CInt = extern

  @name("interop_RSTRING_PTR")
  def RSTRING_PTR(str: VALUE): Ptr[CChar] = extern

  @name("rb_str_new")
  def rb_str_new(ptr: Ptr[CChar], len: CLong): VALUE = extern

  @name("rb_str_new_cstr")
  def rb_str_new_cstr(cstr: CString): VALUE = extern

  @name("rb_str_append")
  def rb_str_append(str1: VALUE, str2: VALUE): VALUE = extern

  @name("rb_str_cat")
  def rb_str_cat(str: VALUE, ptr: Ptr[CChar], len: CLong): VALUE = extern

  @name("rb_str_cat_cstr")
  def rb_str_cat_cstr(str: VALUE, cstr: CString): VALUE = extern

}
