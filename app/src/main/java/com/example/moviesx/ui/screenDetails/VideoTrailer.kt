package com.example.moviesx.ui.screenDetails

import android.os.Handler
import android.os.Looper
import android.view.ViewGroup
import android.widget.FrameLayout
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.moviesx.ui.homeScreen.ErrorScreen
import com.example.moviesx.ui.homeScreen.LoadingScreen
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.YouTubePlayer
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.AbstractYouTubePlayerListener
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView

//
//@Composable
//fun TrailerScreen(movieId: Int, modifier: Modifier = Modifier) {
//    val viewModel: ViewModelVideo = viewModel(factory = ViewModelVideo.Factory)
//    val state = viewModel.videoState
//
//    LaunchedEffect(movieId) {
//        viewModel.getMovieTrailer(movieId)
//    }
//
//    when (state) {
//        is VideoUiState.LoadingV -> LoadingScreen(modifier)
//        is VideoUiState.ErrorV -> ErrorScreen(modifier, onRetrayClick = { viewModel.getMovieTrailer(movieId) })
//        is VideoUiState.Trailer -> {
//            // استخدم أول فيديو أو افحص نوعه
//            val video = state.video.firstOrNull { it.site == "YouTube" && it.type == "Trailer" }
//            if (video != null) {
//                VideoTrailerX(videoId = video, modifier = modifier)
//            } else {
//                Text("لا يوجد إعلان متاح", color = Color.White)
//            }
//        }
//    }
//}



//@Composable
//fun VideoTrailerX(
//    videoId: String,
//    modifier: Modifier = Modifier,
//    onBack: () -> Unit
//) {
//    val context = LocalContext.current
//    val lifecycleOwner = LocalLifecycleOwner.current
//    var isPlayerReady by remember { mutableStateOf(false) }
//
//    BackHandler { onBack() }
//
//    Box(
//        modifier = Modifier
//            .fillMaxSize()
//            .background(Color.Black)
//    ) {
//        if (!isPlayerReady) {
//            CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
//        }
//
//        AndroidView(
//            modifier = Modifier.fillMaxSize(),
//            factory = { ctx ->
//                YouTubePlayerView(ctx).apply {
//                    // ربط دورة الحياة
//                    lifecycleOwner.lifecycle.addObserver(this)
//
//                    this.addYouTubePlayerListener(object : AbstractYouTubePlayerListener() {
//                        override fun onReady(youTubePlayer: YouTubePlayer) {
//                            youTubePlayer.loadVideo(videoId, 0f)
//                            isPlayerReady = true
//                        }
//
//                    })
//                }
//            },
//            update = { view ->
//                // تحديث عند إعادة التركيب (Recomposition)
//                view.enableAutomaticInitialization = true
//            }
//        )
//    }
//}





@Composable
fun VideoTrailerX(videoId:String,
                  modifier: Modifier = Modifier,
                  onBack: () -> Unit
) {
    BackHandler {
        onBack()
    }

    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    if (videoId.isBlank()) {
        Text("معرف الفيديو غير متوفر", color = Color.White, modifier = modifier.padding(16.dp))
        return
    }

    // استخدم remember لتجنب إعادة إنشاء YouTubePlayerView عند التدوير
    val youTubePlayerView = remember {
        YouTubePlayerView(context).apply {
            layoutParams = FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT
            )
        }
    }

    // مراقبة دورة الحياة مرة واحدة فقط
    DisposableEffect(lifecycleOwner) {
        lifecycleOwner.lifecycle.addObserver(youTubePlayerView)

        onDispose {
            lifecycleOwner.lifecycle.removeObserver(youTubePlayerView)
        }
    }

    // إضافة اللاعب مرة واحدة
    LaunchedEffect(videoId) {
        youTubePlayerView.addYouTubePlayerListener(object : AbstractYouTubePlayerListener() {
            override fun onReady(youTubePlayer: YouTubePlayer) {
                // تحميل الفيديو فقط عند الاستعداد
                youTubePlayer.loadVideo(videoId, 0f)
            }
        })
    }

    AndroidView(
        modifier = modifier.fillMaxSize().padding(),
        factory = { youTubePlayerView }
    )
}




















//@Composable
//fun VideoTrailerX(videoId: Int, modifier: Modifier = Modifier) {
//    val context = LocalContext.current
//    val lifecycleOwner = LocalLifecycleOwner.current
//
//    AndroidView(
//        modifier = modifier.padding(16.dp),
//        factory = {
//            val youTubePlayerView = YouTubePlayerView(context).apply {
//                layoutParams = FrameLayout.LayoutParams(
//                    ViewGroup.LayoutParams.MATCH_PARENT,
//                    ViewGroup.LayoutParams.MATCH_PARENT
//                )
//            }
//
//            lifecycleOwner.lifecycle.addObserver(youTubePlayerView)
//
//            youTubePlayerView.addYouTubePlayerListener(object : AbstractYouTubePlayerListener() {
//                override fun onReady(youTubePlayer: YouTubePlayer) {
//                    // تحميل الفيديو عند الجاهزية
//                    youTubePlayer.loadVideo(videoId.toString(), 0f)
//                }
//            })
//
//            youTubePlayerView
//        }
//    )
//}