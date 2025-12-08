/*
 * @Author: issaimaru 
 * @Date: 2025-11-30 14:54:10 
 * @Last Modified by: issaimaru
 * @Last Modified time: 2025-12-01 12:04:22
 */

package decode

import chisel3._

class Top extends Module {
  val io = IO(new Bundle {
    val exit = Output(Bool())
  })
  val core = Module(new Core())
  val memory = Module(new Memory())
  core.io.imem <> memory.io.imem
  io.exit := core.io.exit
}
