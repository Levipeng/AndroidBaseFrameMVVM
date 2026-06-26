package com.quyunshuo.androidbaseframemvvm.common.helper

import com.quyunshuo.androidbaseframemvvm.base.utils.toast

/**
 * 响应code异常统一处理
 *
 * 该方法主要做三件事:
 *
 * - 1.成功(code = [ResponseCodeEnum.SUCCESS])状态下执行 [successBlock]，可以在其中进行数据的发射
 * - 2.在 [ResponseErrorRegistry] 中注册过的业务码，交给其注册的 [ResponseErrorAction] 处理：
 *    - 返回 true  表示已处理（如已弹 toast / 已跳登录页），抛出 [ResponseEmptyException] 终止后续流程
 *    - 返回 false 表示未处理，抛出 [ResponseException] 交给 ViewModel 进一步处理
 * - 3.未在 [ResponseErrorRegistry] 中注册的 code，一律抛出 [ResponseException] 交给 ViewModel
 *
 * 新增需要统一处理的业务码时，无需修改本方法，只需在 App 启动时调用 [ResponseErrorRegistry.register] 注册动作即可。
 *
 * @param code Int code码
 * @param msg String? 错误信息
 * @param successBlock suspend () -> Unit 没有异常的情况下执行的方法体 可以在此处进行数据的发射
 * @throws ResponseException 未进行处理的异常会进行抛出，让ViewModel去做进一步处理
 */
@Throws(ResponseException::class)
suspend fun responseCodeExceptionHandler(
    code: Int,
    msg: String?,
    successBlock: suspend () -> Unit
) {
    // 成功 → 执行成功回调（发射数据等）
    if (code == ResponseCodeEnum.SUCCESS.getCode()) {
        successBlock.invoke()
        return
    }
    // 查表：注册过的业务码交给其注册动作处理
    val action = ResponseErrorRegistry.find(code)
    if (action != null) {
        if (action.invoke(code, msg)) {
            // 已处理 → 终止后续流程
            throw ResponseEmptyException()
        }
    }
    // 未注册 或 注册动作返回 false → 一律上抛交由 ViewModel 处理
    msg?.let {
        toast(it)
    }
    throw ResponseException(ResponseCodeEnum.ERROR, msg ?: "")
}