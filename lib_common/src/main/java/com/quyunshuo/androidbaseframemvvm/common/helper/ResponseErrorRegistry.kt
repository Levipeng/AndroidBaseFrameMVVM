package com.quyunshuo.androidbaseframemvvm.common.helper

/**
 * 业务 code 处理动作
 *
 * @param code  Int    触发该动作的 code 码
 * @param msg   String? 服务器返回的错误信息
 * @return Boolean
 *  - true  表示该异常已被处理过（如已弹 toast / 已跳登录页），将抛出 [ResponseEmptyException] 终止后续流程
 *  - false 表示仍未处理，将抛出 [ResponseException] 交给 ViewModel 进一步处理
 */
typealias ResponseErrorAction = suspend (code: Int, msg: String?) -> Boolean

/**
 * 业务 code → 处理动作 的注册表
 *
 * 解决原先 [responseCodeExceptionHandler] 中 when 分支需要随业务不断膨胀的问题：
 * 新增需要统一处理的业务码时，只需调用 [register] 注册一个动作，
 * [responseCodeExceptionHandler] 本身保持不变（开闭原则）。
 *
 * 注册时机：App 启动时（如 [com.quyunshuo.androidbaseframemvvm.common.CommonApplication.initByFrontDesk]）注册一次即可，
 * 运行时为只读访问。
 *
 * @author Qu Yunshuo
 * @since 2021/7/9
 */
object ResponseErrorRegistry {

    private val handlers = HashMap<Int, ResponseErrorAction>()

    /**
     * 注册一个业务码的处理动作
     * @param code   Int 业务码
     * @param action ResponseErrorAction 处理动作
     */
    fun register(code: Int, action: ResponseErrorAction) {
        handlers[code] = action
    }

    /**
     * 查找业务码对应的处理动作
     * @param code Int 业务码
     * @return [ResponseErrorAction]? 返回 null 表示该 code 未被框架统一处理
     */
    fun find(code: Int): ResponseErrorAction? = handlers[code]
}
