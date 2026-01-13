package a4;

import v.v0;
import v.x1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class e extends j3.i implements o3.e {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f65h;

    /* renamed from: i, reason: collision with root package name */
    public int f66i;

    /* renamed from: j, reason: collision with root package name */
    public Object f67j;

    /* renamed from: k, reason: collision with root package name */
    public Object f68k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f69l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(Object obj, Object obj2, h3.d dVar, int i4) {
        super(2, dVar);
        this.f65h = i4;
        this.f68k = obj;
        this.f69l = obj2;
    }

    @Override // o3.e
    public final Object g(Object obj, Object obj2) {
        w3.s sVar = (w3.s) obj;
        h3.d dVar = (h3.d) obj2;
        switch (this.f65h) {
        }
        return ((e) i(dVar, sVar)).l(d3.n.f1059a);
    }

    @Override // j3.a
    public final h3.d i(h3.d dVar, Object obj) {
        switch (this.f65h) {
            case 0:
                e eVar = new e((z3.f) this.f68k, (g) this.f69l, dVar, 0);
                eVar.f67j = obj;
                return eVar;
            case 1:
                return new e((y3.c) this.f69l, dVar);
            default:
                e eVar2 = new e((x1) this.f68k, (v0) this.f69l, dVar, 2);
                eVar2.f67j = obj;
                return eVar2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0074 A[Catch: all -> 0x0047, TryCatch #2 {all -> 0x0047, blocks: (B:16:0x0043, B:27:0x006c, B:29:0x0074, B:30:0x0082, B:36:0x0090, B:24:0x005f, B:38:0x0093, B:40:0x0098, B:41:0x0099, B:23:0x0059, B:31:0x0083, B:33:0x0089), top: B:78:0x0037, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x009a  */
    /* JADX WARN: Type inference failed for: r4v10, types: [y3.q] */
    /* JADX WARN: Type inference failed for: r5v2, types: [w3.a, y3.o] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0069 -> B:27:0x006c). Please report as a decompilation issue!!! */
    @Override // j3.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object l(java.lang.Object r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 302
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a4.e.l(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(y3.c cVar, h3.d dVar) {
        super(2, dVar);
        this.f65h = 1;
        this.f69l = cVar;
    }
}
