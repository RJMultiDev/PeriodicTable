package rj.periodictable.data

/**
 * 元素分类
 */
enum class ElementCategory(val chineseName: String) {
    ALKALI_METAL("碱金属"),
    ALKALINE_EARTH_METAL("碱土金属"),
    TRANSITION_METAL("过渡金属"),
    POST_TRANSITION_METAL("后过渡金属"),
    METALLOID("准金属"),
    NONMETAL("非金属"),
    HALOGEN("卤素"),
    NOBLE_GAS("稀有气体"),
    LANTHANIDE("镧系"),
    ACTINIDE("锕系"),
    UNKNOWN("未知");
}

/**
 * 元素数据模型
 */
data class Element(
    val atomicNumber: Int,           // 原子序数
    val symbol: String,              // 元素符号
    val name: String,                // 英文名
    val chineseName: String,         // 中文名
    val atomicMass: Double,          // 原子量
    val category: ElementCategory,   // 分类
    val period: Int,                 // 周期
    val group: Int,                  // 族 (0 for lanthanides/actinides)
    val electronConfiguration: String, // 电子构型
    val electronegativity: Double?,  // 电负性 (Pauling)
    val density: Double?,            // 密度 g/cm³
    val meltingPoint: Double?,       // 熔点 K
    val boilingPoint: Double?,       // 沸点 K
    val discoveryYear: Int?,         // 发现年份
    val gridRow: Int,                // 周期表网格行
    val gridCol: Int,                // 周期表网格列
) {
    /** 获取元素的简短显示名 */
    val displayName: String
        get() = if (chineseName.isNotEmpty()) chineseName else name
}
