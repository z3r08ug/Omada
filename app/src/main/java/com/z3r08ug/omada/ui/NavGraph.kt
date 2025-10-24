package com.z3r08ug.omada.ui

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.z3r08ug.core.domain.model.Photo
import com.z3r08ug.details.ui.DetailsScreen
import com.z3r08ug.gallery.ui.GalleryScreen
import kotlinx.serialization.json.Json
import java.net.URLDecoder
import java.net.URLEncoder

@Composable
fun NavGraph(
    navController: NavHostController,
    innerPadding: PaddingValues
) {
    NavHost(navController = navController, startDestination = "gallery") {
        composable("gallery") {
            GalleryScreen(
                innerPadding = innerPadding,
                onPhotoClick = {
                    val photoJson = Json.encodeToString(Photo.serializer(), it)
                    val encodedJson = URLEncoder.encode(photoJson, "UTF-8")
                    navController.navigate("details/$encodedJson")
                }
            )
        }
        composable(
            route = "details/{photoJson}",
            arguments = listOf(navArgument("photoJson") { type = NavType.StringType })
        ) {
            val encodedJson = it.arguments?.getString("photoJson")!!
            val photoJson = URLDecoder.decode(encodedJson, "UTF-8")
            val photo = Json.decodeFromString(Photo.serializer(), photoJson)
            DetailsScreen(photo = photo)
        }
    }
}