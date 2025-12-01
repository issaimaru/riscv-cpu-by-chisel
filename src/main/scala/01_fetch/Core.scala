/*
 * @Author: issaimaru 
 * @Date: 2025-12-01 12:05:50 
 * @Last Modified by: issaimaru
 * @Last Modified time: 2025-12-01 12:47:39
 */
 
package fetch

import chisel3._
import common.Consts._

class Core extends Module {
    val io = IO(new Bundle {
        val imem = Flipped(new ImemPortIO())
        val exit = Output(Bool())
    })

    val regfile = Mem(32, UInt(WORD_LEN.W))

    //**********************************
    // Instruction Fetch (IF) Stage
    
    val pc_reg = RegInit(START_ADDR)//プログラムカウンタのレジスタをSTRT_ADDRで初期化
    pc_reg := pc_reg + 4.U(WORD_LEN.W)//次の命令アドレスを計算
    io.imem.addr := pc_reg//命令メモリのアドレスポートにpc_regを接続
    val inst = io.imem.inst//命令メモリから返ってきた命令を取得

    //**********************************

    //**********************************
  // Debug
  io.exit := (inst === 0x34333231.U(WORD_LEN.W))
  printf(p"pc_reg : 0x${Hexadecimal(pc_reg)}\n")
  printf(p"inst   : 0x${Hexadecimal(inst)}\n")
  printf("---------\n")
}