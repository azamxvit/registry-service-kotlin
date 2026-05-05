# Retrofit / OkHttp
-keepattributes Signature
-keepattributes Exceptions
-keepclassmembers,allowshrinking,allowobfuscation interface * {
    @retrofit2.http.* <methods>;
}

# Gson (DTOs used with Retrofit)
-keep class org.example.animeapp.network.dto.** { <fields>; }
