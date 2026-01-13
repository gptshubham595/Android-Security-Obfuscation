package z1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class e extends o.d {
    @Override // o.d
    public final boolean b(g gVar, c cVar) {
        c cVar2 = c.f3970b;
        synchronized (gVar) {
            try {
                if (gVar.f3985e != cVar) {
                    return false;
                }
                gVar.f3985e = cVar2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // o.d
    public final boolean c(g gVar, Object obj, Object obj2) {
        synchronized (gVar) {
            try {
                if (gVar.f3984d != obj) {
                    return false;
                }
                gVar.f3984d = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // o.d
    public final boolean d(g gVar, f fVar, f fVar2) {
        synchronized (gVar) {
            try {
                if (gVar.f3986f != fVar) {
                    return false;
                }
                gVar.f3986f = fVar2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // o.d
    public final void v(f fVar, f fVar2) {
        fVar.f3979b = fVar2;
    }

    @Override // o.d
    public final void w(f fVar, Thread thread) {
        fVar.f3978a = thread;
    }
}
