package rj.periodictable.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import rj.periodictable.ui.category.CategoryElementsScreen
import rj.periodictable.ui.category.CategoryListScreen
import rj.periodictable.ui.element.ElementDetailScreen
import rj.periodictable.ui.home.HomeScreen
import rj.periodictable.ui.table.PeriodicTableScreen

object Routes {
    const val HOME = "home"
    const val TABLE = "table"
    const val CATEGORY_LIST = "categories"
    const val CATEGORY_ELEMENTS = "category/{categoryName}"
    const val ELEMENT_DETAIL = "element/{atomicNumber}"

    fun categoryElements(categoryName: String) = "category/$categoryName"
    fun elementDetail(atomicNumber: Int) = "element/$atomicNumber"
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Routes.HOME) {
        composable(Routes.HOME) {
            HomeScreen(
                onTableClick = { navController.navigate(Routes.TABLE) },
                onCategoryClick = { navController.navigate(Routes.CATEGORY_LIST) },
                onElementClick = { navController.navigate(Routes.elementDetail(it)) },
            )
        }
        composable(Routes.TABLE) {
            PeriodicTableScreen(
                onElementClick = { navController.navigate(Routes.elementDetail(it)) },
                onBack = { navController.popBackStack() },
            )
        }
        composable(Routes.CATEGORY_LIST) {
            CategoryListScreen(
                onCategoryClick = { navController.navigate(Routes.categoryElements(it.name)) },
                onBack = { navController.popBackStack() },
            )
        }
        composable(
            Routes.CATEGORY_ELEMENTS,
            arguments = listOf(navArgument("categoryName") { type = NavType.StringType })
        ) { backStackEntry ->
            val categoryName = backStackEntry.arguments?.getString("categoryName") ?: return@composable
            CategoryElementsScreen(
                categoryName = categoryName,
                onElementClick = { navController.navigate(Routes.elementDetail(it)) },
                onBack = { navController.popBackStack() },
            )
        }
        composable(
            Routes.ELEMENT_DETAIL,
            arguments = listOf(navArgument("atomicNumber") { type = NavType.IntType })
        ) { backStackEntry ->
            val atomicNumber = backStackEntry.arguments?.getInt("atomicNumber") ?: return@composable
            ElementDetailScreen(
                atomicNumber = atomicNumber,
                onBack = { navController.popBackStack() },
            )
        }
    }
}
