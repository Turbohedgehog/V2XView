#include <jni.h>
#include <string>

extern "C" JNIEXPORT jstring JNICALL
Java_com_navio_v2xview_MainActivity_stringFromJNI(
        JNIEnv* env,
        jobject /* this */) {
    std::string hello = "Hello from C++";
    return env->NewStringUTF(hello.c_str());
}

extern "C" JNIEXPORT jobjectArray JNICALL
Java_com_navio_v2xview_MainActivity_getNativeGeoPoints(
        JNIEnv* env,
        jobject /* this */
) {
    jclass geo_point_class = env->FindClass("org/osmdroid/util/GeoPoint");
    jmethodID geo_point_init_method_id = env->GetMethodID(geo_point_class, "<init>", "(DD)V");
    static constexpr jsize kNumPoints = 3;
    jobjectArray geo_point_array = env->NewObjectArray(
            kNumPoints,
            geo_point_class,
            nullptr);

    jobject geo_point_1 = env->NewObject(
            geo_point_class,
            geo_point_init_method_id,
            59.921988,
            30.340033);
    env->SetObjectArrayElement(geo_point_array, 0, geo_point_1);

    jobject geo_point_2 = env->NewObject(
            geo_point_class,
            geo_point_init_method_id,
            59.922419,
            30.340423);
    env->SetObjectArrayElement(geo_point_array, 1, geo_point_2);

    jobject geo_point_3 = env->NewObject(
            geo_point_class,
            geo_point_init_method_id,
            59.922826,
            30.341242);
    env->SetObjectArrayElement(geo_point_array, 2, geo_point_3);

    return geo_point_array;
}