#include <ruby.h>

// Interpreter

void interop_RUBY_INIT_STACK()
{
    RUBY_INIT_STACK;
}

// Special consts

VALUE interop_Qnil()
{
    return Qnil;
}

VALUE interop_Qfalse()
{
    return Qfalse;
}

VALUE interop_Qtrue()
{
    return Qtrue;
}

bool interop_RB_TEST(VALUE obj)
{
    return RB_TEST(obj);
}

bool interop_RB_NIL_P(VALUE obj)
{
    return RB_NIL_P(obj);
}

// Integer

VALUE interop_RB_INT2NUM(int n)
{
    return RB_INT2NUM(n);
}

int interop_RB_NUM2INT(VALUE obj)
{
    return RB_NUM2INT(obj);
}

// Float

VALUE interop_DBL2NUM(double d)
{
    return DBL2NUM(d);
}

double interop_NUM2DBL(VALUE num)
{
    return NUM2DBL(num);
}

double interop_RFLOAT_VALUE(VALUE num)
{
    return RFLOAT_VALUE(num);
}

// String

VALUE interop_StringValue(VALUE obj)
{
    return StringValue(obj);
}

char *interop_StringValuePtr(VALUE obj)
{
    return StringValuePtr(obj);
}

char *interop_StringValueCStr(VALUE obj)
{
    return StringValueCStr(obj);
}

long interop_RSTRING_LEN(VALUE str)
{
    return RSTRING_LEN(str);
}

int interop_RSTRING_LENINT(VALUE str)
{
    return RSTRING_LENINT(str);
}

char *interop_RSTRING_PTR(VALUE str)
{
    return RSTRING_PTR(str);
}
