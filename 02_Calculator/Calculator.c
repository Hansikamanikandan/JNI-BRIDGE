#include <jni.h>
#include <stdio.h>
#include "Calculator.h"
JNIEXPORT jint JNICALL Java_Calculator_add
  (JNIEnv *env, jclass cls, jint a, jint b)
{
    return a + b;
}
JNIEXPORT jint JNICALL Java_Calculator_sub
  (JNIEnv *env, jclass cls, jint a, jint b)
{
    return a - b;
}
