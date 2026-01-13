package w3;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class p extends h3.a implements h3.f {

    /* renamed from: e, reason: collision with root package name */
    public static final o f3697e = new o(h3.e.f1456d, new b.w(29));

    public p() {
        super(h3.e.f1456d);
    }

    @Override // h3.a, h3.i
    public final h3.g c(h3.h hVar) {
        h3.g gVar;
        p3.g.e(hVar, "key");
        if (hVar instanceof o) {
            o oVar = (o) hVar;
            h3.h hVar2 = this.f1450d;
            if ((hVar2 == oVar || oVar.f3695e == hVar2) && (gVar = (h3.g) oVar.f3694d.h(this)) != null) {
                return gVar;
            }
        } else if (h3.e.f1456d == hVar) {
            return this;
        }
        return null;
    }

    public abstract void i(h3.i iVar, Runnable runnable);

    public boolean j(h3.i iVar) {
        return !(this instanceof f1);
    }

    public p l(int i4) {
        b4.a.a(i4);
        return new b4.h(this, i4);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
    
        if (((h3.g) r3.f3694d.h(r2)) == null) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0022, code lost:
    
        if (h3.e.f1456d == r3) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0026, code lost:
    
        return h3.j.f1457d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0027, code lost:
    
        return r2;
     */
    @Override // h3.a, h3.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final h3.i q(h3.h r3) {
        /*
            r2 = this;
            java.lang.String r0 = "key"
            p3.g.e(r3, r0)
            boolean r0 = r3 instanceof w3.o
            if (r0 == 0) goto L20
            w3.o r3 = (w3.o) r3
            h3.h r0 = r2.f1450d
            if (r0 == r3) goto L15
            h3.h r1 = r3.f3695e
            if (r1 != r0) goto L14
            goto L15
        L14:
            return r2
        L15:
            o3.c r3 = r3.f3694d
            java.lang.Object r3 = r3.h(r2)
            h3.g r3 = (h3.g) r3
            if (r3 == 0) goto L27
            goto L24
        L20:
            h3.e r0 = h3.e.f1456d
            if (r0 != r3) goto L27
        L24:
            h3.j r3 = h3.j.f1457d
            return r3
        L27:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: w3.p.q(h3.h):h3.i");
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + u.e(this);
    }
}
