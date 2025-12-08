/*
 * @Author: issaimaru 
 * @Date: 2025-12-01 12:27:28 
 * @Last Modified by: issaimaru
 * @Last Modified time: 2025-12-01 12:46:09
 */

package decode

import chisel3._
import chisel3.util._
import chisel3.util.experimental.loadMemoryFromFile
import common.Consts._

class ImemPortIO extends Bundle {
    val addr = Input(UInt(WORD_LEN.W))
    val inst = Output(UInt(WORD_LEN.W))
}

class Memory extends Module {
    val io = IO(new Bundle() {
        val imem = new ImemPortIO()
    })

    val mem = Mem(16384, UInt(8.W))

    //メモリデータをロード
    loadMemoryFromFile(mem, "src/hex/fetch.hex")

    //各アドレスに格納された8bitデータを4つ連結して32bit命令を生成
    io.imem.inst := Cat(
        mem(io.imem.addr + 3.U),
        mem(io.imem.addr + 2.U),
        mem(io.imem.addr + 1.U),
        mem(io.imem.addr)
    )
}