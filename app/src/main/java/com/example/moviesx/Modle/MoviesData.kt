package com.example.moviesx.Modle

import kotlinx.serialization.Serializable
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query


@Serializable
data class VideoApiResponseSeries(
    val results: List<VidesSeries>
)

@Serializable
data class VidesSeries(
    val id: String,
    val key: String,
    val name: String,
    val type: String,
    val official: Boolean,
    val site: String
)


@Serializable
data class SeriesApiResponse(
    val results: List<SeriesData>
)

@Serializable
data class SeriesData(
    val id: Int,
    val name: String, // بدلاً من title في الأفلام
    val original_name: String, // بدلاً من original_title
    val overview: String,
    val poster_path: String? = null,
    val backdrop_path: String? = null,
    val first_air_date: String? = null, // بدلاً من release_date
    val vote_average: Double = 0.0,
    val vote_count: Int = 0,
    val original_language: String? = null,
    val popularity: Double = 0.0,
    val genre_ids: List<Int> = emptyList(),
    val origin_country: List<String> = emptyList() // خاص بالمسلسلات
)



@Serializable
data class CreditsResponse(
    val cast:List<CastMember>
)

@Serializable
data class CastMember(
    val id:Int,
    val name:String,
    val gender:Int,
    val profile_path:String?,
    val character:String,
    val order:Int
)




@Serializable
data class VideoApiResponseMovie(
    val results: List<VidesData>,


    )

@Serializable
data class VidesData(
    val id: String,
    val key: String,
    val name: String,
    val type: String ,
    val official: Boolean,
    val site: String


)


@Serializable
data class MoviesApiResponse(
    val results: List<MoviesData>
)

@Serializable
data class MoviesData(
    // معرف الفيلم (رقم فريد لكل فيلم)
    val id: Int,

    // عنوان الفيلم الحالي (قد يكون مترجم أو معدل حسب اللغة المطلوبة)
    val title: String,

    // العنوان الأصلي للفيلم كما هو في لغة إنتاجه
    val original_title: String,

    // ملخص أو وصف مختصر لقصة الفيلم
    val overview: String,

    // مسار صورة البوستر (الغلاف) للفيلم - يمكن دمجه مع https://image.tmdb.org/t/p/w500/
    val poster_path: String? = null,

    // صورة خلفية الفيلم (تُستخدم غالبًا كخلفية كبيرة في التطبيقات)
    val backdrop_path: String? = null,

    // تاريخ إصدار الفيلم بصيغة yyyy-MM-dd
    val release_date: String? = null,

    // متوسط التقييم من المستخدمين (مثلاً 7.5 من 10)
    val vote_average: Double = 0.0,

    // عدد المستخدمين الذين صوتوا للفيلم
    val vote_count: Int = 0,

    // هل الفيلم مخصص للبالغين فقط (18+)؟
    val adult: Boolean = false,

    // اللغة الأصلية التي تم إنتاج الفيلم بها (مثل "en" أو "ar")
    val original_language: String? = null,

    // مدى شهرة الفيلم (يُستخدم لترتيب النتائج أحيانًا)
    val popularity: Double = 0.0,

    // هل يوجد فيديو دعائي لهذا الفيلم؟
    val video: Boolean = false,

    // قائمة تحتوي على أرقام تصنيفات الفيلم (genre IDs) مثل 28 للأكشن، 35 للكوميديا، إلخ
    val genre_ids: List<Int> = emptyList()
)















/*@Serializable
data class MoviesApiResponse(
    val page: Int,
    val results: List<MoviesData>,
    val total_results: Int  ,
    val total_pages: Int

)

@Serializable
data class MoviesData(
    val id: Int,
    val title: String,
    val overview: String,
    val poster_path: String? = null,
    val backdrop_path: String? = null,
    val release_date: String? = null,
    val vote_average: Double = 0.0
)*/



//    id("org.jetbrains.kotlin.plugin.serialization") version "1.8.10"