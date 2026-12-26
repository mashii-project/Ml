package com.bytedance.librarian.elf;

import com.bytedance.librarian.elf.c;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: Program32Header.java */
/* loaded from: classes.dex */
public class g extends c.AbstractC0093c {
    public g(f fVar, c.b bVar, long j) {
        ByteBuffer allocate = ByteBuffer.allocate(4);
        allocate.order(bVar.bigEndian ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        long j2 = bVar.phoff + (j * bVar.phentsize);
        this.type = fVar.c(allocate, j2);
        this.offset = fVar.c(allocate, 4 + j2);
        this.vaddr = fVar.c(allocate, 8 + j2);
        this.memsz = fVar.c(allocate, j2 + 20);
    }
}
