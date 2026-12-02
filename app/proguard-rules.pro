# =====================================================================
#  TECNOVENTAS - Reglas R8 / ProGuard (Avance 5.1)
#  Evitan que la serialización JSON y Retrofit fallen en la variante release.
# =====================================================================

# ---------- Atributos necesarios (genéricos, anotaciones, corrutinas) ----------
-keepattributes Signature, InnerClasses, EnclosingMethod, Exceptions
-keepattributes *Annotation*, RuntimeVisibleAnnotations, RuntimeVisibleParameterAnnotations, AnnotationDefault
# Conserva número de línea en los reportes de error (el nombre del archivo se oculta)
-keepattributes SourceFile, LineNumberTable
-renamesourcefileattribute SourceFile

# ---------- Modelos de datos (data classes serializables) ----------
-keep class com.example.app_movil_tecnoventas.Modelo.** { *; }
-keepclassmembers class com.example.app_movil_tecnoventas.Modelo.** { *; }

# ---------- kotlinx.serialization ----------
-keep @kotlinx.serialization.Serializable class ** { *; }
-keepclassmembers @kotlinx.serialization.Serializable class ** {
    *** Companion;
    *** INSTANCE;
    kotlinx.serialization.KSerializer serializer(...);
}
-keepclasseswithmembers class **$$serializer { *; }
-keepclassmembers class ** {
    @kotlinx.serialization.SerialName <fields>;
}
-keep class kotlinx.serialization.SerialName
-keepclassmembers class kotlinx.serialization.json.** { *** Companion; }
-keepclasseswithmembers class kotlinx.serialization.json.** {
    kotlinx.serialization.KSerializer serializer(...);
}
-dontnote kotlinx.serialization.**
-dontwarn kotlinx.serialization.**

# ---------- Retrofit 2 ----------
-keep interface com.example.app_movil_tecnoventas.InterfaceApi.** { *; }
-keep class com.example.app_movil_tecnoventas.InterfaceApi.** { *; }
-keepclassmembers,allowshrinking,allowobfuscation interface * {
    @retrofit2.http.* <methods>;
}
-keep,allowobfuscation,allowshrinking interface retrofit2.Call
-keep,allowobfuscation,allowshrinking class retrofit2.Response
-keep,allowobfuscation,allowshrinking class kotlin.coroutines.Continuation
-keep class retrofit2.** { *; }
-dontwarn retrofit2.**
-dontwarn javax.annotation.**
-dontwarn kotlin.Unit
-dontwarn retrofit2.KotlinExtensions
-dontwarn retrofit2.KotlinExtensions$*
-dontwarn org.codehaus.mojo.animal_sniffer.*

# ---------- OkHttp 4 / Okio ----------
-keep class okhttp3.** { *; }
-keep interface okhttp3.** { *; }
-dontwarn okhttp3.**
-dontwarn okio.**
-dontwarn org.conscrypt.**
-dontwarn org.bouncycastle.**
-dontwarn org.openjsse.**

# ---------- Glide ----------
-keep class com.bumptech.glide.** { *; }
-keep public class * implements com.bumptech.glide.module.GlideModule
-keep class * extends com.bumptech.glide.module.AppGlideModule {
    <init>(...);
}
-keep public enum com.bumptech.glide.load.ImageHeaderParser$** {
    **[] $VALUES;
    public *;
}
-keep class com.bumptech.glide.load.data.ParcelFileDescriptorRewinder$InternalRewinder {
    *** rewind();
}
-dontwarn com.bumptech.glide.**

# ---------- Corrutinas ----------
-keepnames class kotlinx.coroutines.internal.MainDispatcherFactory {}
-keepnames class kotlinx.coroutines.CoroutineExceptionHandler {}
-dontwarn kotlinx.coroutines.**
