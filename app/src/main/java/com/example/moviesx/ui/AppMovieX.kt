
package com.example.moviesx.ui

import DetailsSeriesScreen
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.moviesx.ui.LogInAndSingUp.SignUpScreen
import com.example.moviesx.ui.homeScreen.HomeScreen
import com.example.moviesx.ui.screenDetails.DetailsMovieScreen
import com.example.moviesx.ui.screenDetails.FavoriteScreen
import com.example.moviesx.ui.screenDetails.VideoTrailerX


@Composable
fun MovieAppNavigation(
    viewModel: MovieViewModel = viewModel(factory = MovieViewModel.Factory),
    favorite:(String) -> Unit
) {
    val navController = rememberNavController()
    val favoriteUistate by viewModel.favorteUistate.collectAsState()

    NavHost(navController = navController, startDestination ="SingUp" ) {


        composable("SingUp"){
           SignUpScreen(
               onLogInClick = {},
               onSignUpSuccess = {
                   navController.navigate("home")
               }
           )
        }


        composable("home") {
            val movieUiState = viewModel.movieState
            HomeScreen(
                movieUiState = movieUiState,
                retryAc = { viewModel.getMovies_Tv() },
                onMovieClick = { movie ->
                    navController.navigate("detailsMovie/${movie.id}")
                },
                onSeriesClick = { series ->
                    navController.navigate("detailsSeries/${series.id}")
                },
                favoriteData = favoriteUistate,
                onClickfavorite = { series -> favorite(series.id.toString()) },
                onClickfavoritem = { movie -> favorite(movie.id.toString()) },
                onClickFavoriteScreen = {navController.navigate("favorite")},
            )
        }
        composable("favorite"){
            //الذكاء الاصطناعي سواها

//            val movieList = (viewModel.movieState as? MovieUiState.Success)?.Movies ?: emptyList()
//            val seriesList = (viewModel.movieState as? MovieUiState.Success)?.Series ?: emptyList()
//
//            val favorites = viewModel.favorteUistate.collectAsState()
//            val favoriteState = favorites.value
//
//            val filteredMovies = movieList.filter { it.id.toString() in favoriteState.Favorite }
//            val filteredSeries = seriesList.filter { it.id.toString() in favoriteState.Favorite }
//
//            FavoriteScreen(
//                moviesData = filteredMovies,
//                seriesData = filteredSeries,
//                listfavoriteMovie = favoriteState.Favorite,
//                onClikMovie = { movie ->
//                    navController.navigate("detailsMovie/${movie.id}")
//                },
//                onClikfavoriteMovie = { movie ->
//                    viewModel.favorite(movie.id.toString())
//                },
//                listfavoriteSeries = favoriteState.Favorite,
//                onClikSeries = { series ->
//                    navController.navigate("detailsSeries/${series.id}")
//                },
//                onClikfavoriteSeries = { series ->
//                    viewModel.favorite(series.id.toString())
//                }, modifier = Modifier.background(color = Color.Black)
//            )
        val series =(viewModel.movieState as? MovieUiState.Success)?.Series ?: emptyList()
            val movies = (viewModel.movieState as? MovieUiState.Success)?.Movies ?: emptyList()
            val favorites = viewModel.favorteUistate.collectAsState().value.Favorite
            val favoriteSeries = series.filter { it.id.toString() in favorites }
            val favoriteMovies = movies.filter { it.id.toString() in favorites }

            FavoriteScreen(
                onClikfavoriteSeries = { series -> viewModel.favorite(series.id.toString()) },
                seriesData = favoriteSeries,
                onClikSeries = { series ->
                    navController.navigate("detailsSeries/${series.id}")
                },
                listSeries = favorites,
                moviesData = favoriteMovies,
                onClickfavoriteMovie = { movie ->viewModel.favorite(movie.id.toString()) },
                onClikMovie = { movie->
                    navController.navigate("detailsMovie/${movie.id}")
                },
            )

        }
        composable(
            route = "detailsSeries/{seriesId}",
            arguments = listOf(navArgument("seriesId") { type = NavType.IntType })
        ) { backStackEntry ->
            val seriesId = backStackEntry.arguments?.getInt("seriesId") ?: return@composable

            // ابحث عن بيانات الفيلم من الحالة الحالية
            val series = (viewModel.movieState as? MovieUiState.Success)
                ?.Series
                ?.firstOrNull { it.id == seriesId }

            if (viewModel.castList.isEmpty()) {
                viewModel.getSeriesCast(seriesId)}

            series?.let {

                DetailsSeriesScreen(
                    series =series,
                    viewModel = viewModel,
                    onBack = { navController.popBackStack() },
                    cast =viewModel.castMap[seriesId] ?: emptyList()
                )

            }
        }
        composable(
            route = "detailsMovie/{movieId}",
            arguments = listOf(navArgument("movieId") { type = NavType.IntType })
        ) { backStackEntry ->
            val movieId = backStackEntry.arguments?.getInt("movieId") ?: return@composable

            // ابحث عن بيانات الفيلم من الحالة الحالية
            val movie = (viewModel.movieState as? MovieUiState.Success)
                ?.Movies
                ?.firstOrNull { it.id == movieId }

            if (viewModel.castList.isEmpty()) {
                viewModel.getMovieCast(movieId)}

            movie?.let {

                DetailsMovieScreen(
                    movie = movie,
                    viewModel = viewModel,
                    onBack = { navController.popBackStack() },

                    cast =viewModel.castMap[movieId] ?: emptyList()
                )
            }
        }

        composable(
            route = "trailer/{videoId}",
            arguments = listOf(navArgument("videoId") { type = NavType.StringType })
        ) { backStackEntry ->
            val videoId = backStackEntry.arguments?.getString("videoId",) ?: ""
            VideoTrailerX(videoId = videoId,
                onBack = { navController.popBackStack() })
        }
   }
}







//enum class MovieScreen(val route: String) {
//    Start("start"),
//    Details("details/{movieId}"),     // <-- نحتاج movieId
//    Trailer("trailer/{videoId}")      // <-- نحتاج videoId من YouTube
//}
//
//@Composable
//fun MovieAppBar(
//    currentScreen: MovieScreen,
//    canNavigateBack: Boolean,
//    navigateUp: () -> Unit,
//    modifier: Modifier = Modifier
//) {
//    TopAppBar(
//        title = {},
//        colors = TopAppBarDefaults.largeTopAppBarColors(
//            containerColor = Color.Black,
//        ),
//        modifier = modifier,
//        navigationIcon = {
//            if (canNavigateBack) {
//                IconButton(onClick = navigateUp) {
//                    Icon(
//                        imageVector = Icons.Filled.ArrowBack,
//                        contentDescription = stringResource(R.string.Back)
//                    )
//                }
//            }
//        }
//    )
//}
//
//
//@Composable
//fun MovieApp(
//    viewModel: MovieViewModel = viewModel(),
//    navController: NavHostController = rememberNavController()
//) {
//    // Get current back stack entry
//    val backStackEntry by navController.currentBackStackEntryAsState()
//    // Get the name of the current screen
//    val currentScreen = MovieScreen.valueOf(
//        backStackEntry?.destination?.route ?: MovieScreen.Start.name
//    )
//
//
//    Scaffold(
//        topBar = {
//            MovieAppBar(
//                currentScreen = currentScreen,
//                canNavigateBack = navController.previousBackStackEntry != null,
//                navigateUp = { navController.navigateUp() }
//            )
//        }
//    ) {innerPadding ->
//        NavHost(
//            navController = navController,
//            startDestination = MovieScreen.Start.name,
//            modifier = Modifier
//                .fillMaxSize()
//                .verticalScroll(rememberScrollState())
//                .padding(innerPadding)
//        ){
//            composable(route = MovieScreen.Start.route){
//                HomeScreen(
//                    movieUiState = viewModel.movieState,
//                    retryAc = { viewModel.getMovies() },
//                    onMovieClick = { movie ->
//                        navController.navigate("details/${movie.id}")
//                    }
//                )
//
//
//
//
//            }
//
//            composable(
//                route = MovieScreen.Details.route,
//                arguments = listOf(navArgument("movieId") { type = NavType.IntType })
//            ) { backStackEntry ->
//                val movieId = backStackEntry.arguments?.getInt("movieId") ?: return@composable
//
//                val movie = (viewModel.movieState as? MovieUiState.Success)
//                    ?.Movies
//                    ?.find { it.id == movieId }
//
//                if (movie != null) {
//                    DetailsMovie(
//                        moviesData = movie,
//                        onBack = { navController.popBackStack() },
//                        onStartTrailer = {
//                            viewModel.getMovieTrailer(movie.id)
//                            navController.navigate("trailer/${movie.id}")
//                        }
//                    )
//                }
//            }
//
//            composable(
//                route = "${MovieScreen.Trailer.name}/{videoId}",
//                arguments = listOf(navArgument("videoId") { type = NavType.StringType })
//            ) { backStackEntry ->
//                val videoId = backStackEntry.arguments?.getString("videoId") ?: ""
//               VideoTrailerX(videoId = videoId)
//            }
//
//
//
//
//        }
//
//
//
//    }
//
//
//}
//@Preview
//@Composable
//fun PreviewX(){
//    MaterialTheme{
//
//
//    }
//}