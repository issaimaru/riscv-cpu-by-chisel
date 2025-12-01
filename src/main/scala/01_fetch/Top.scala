/*
 * @Author: issaimaru 
 * @Date: 2025-11-30 14:54:10 
 * @Last Modified by: issaimaru
 * @Last Modified time: 2025-12-01 12:04:22
 */

package fetch


import chisel3._
import common.Consts._ 

class Top extends Module {
    val io = IO(new Bundle {
        val exit = Output(Bool())//exit信号の出力ポート
    })

    val core = Module(new Core())//Coreモジュールのインスタンス化
    val memory = Module(new Memory())//Memoryモジュールのインスタンス化
    core.io.imem <> memory.io.imem//coreのimemポートとmemoryのimemポートを一括接続
    io.exit := core.io.exit
}