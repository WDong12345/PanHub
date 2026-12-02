package com.yunx.app.ui.viewmodel

/**
 * 主账号切换判定：返回「从一个已登录账号变成另一个已登录账号」的平台下标。
 *
 * - `null → 真实 id`（启动首帧账号流还没吐出数据）不算切换：ViewModel 启动时已 loadRoot 过；
 * - `id → null`（登出）不算切换：以未登录状态重载只会留下「请先登录」错误态；
 * - 同 id 覆盖（日常重登）不算切换：由登录页 onSaved 单独负责重置。
 */
internal fun detectAccountSwitches(
    previous: List<String?>,
    current: List<String?>
): Set<Int> {
    val out = mutableSetOf<Int>()
    current.forEachIndexed { index, id ->
        val prev = previous.getOrNull(index)
        if (prev != null && id != null && prev != id) out += index
    }
    return out
}
