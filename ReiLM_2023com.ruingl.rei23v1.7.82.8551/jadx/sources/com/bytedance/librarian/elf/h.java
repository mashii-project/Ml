package com.bytedance.librarian.elf;

import com.bytedance.librarian.elf.c;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: Program64Header.java */
/* loaded from: classes.dex */
public class h extends c.AbstractC0093c {
    public h(f fVar, c.b bVar, long j) {
        ByteBuffer allocate = ByteBuffer.allocate(8);
        allocate.order(bVar.bigEndian ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        long j2 = bVar.phoff + (j * bVar.phentsize);
        this.type = fVar.c(allocate, j2);
        this.offset = fVar.b(allocate, 8 + j2);
        this.vaddr = fVar.b(allocate, 16 + j2);
        this.memsz = fVar.b(allocate, j2 + 40);
    }
}
