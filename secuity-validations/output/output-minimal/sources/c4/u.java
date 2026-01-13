package c4;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class u {

    /* renamed from: a, reason: collision with root package name */
    public final Object f1493a;

    /* renamed from: b, reason: collision with root package name */
    public final j f1494b;

    /* renamed from: c, reason: collision with root package name */
    public final u3.q f1495c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f1496d;

    /* renamed from: e, reason: collision with root package name */
    public final Throwable f1497e;

    public u(Object obj, j jVar, u3.q qVar, Object obj2, Throwable th) {
        this.f1493a = obj;
        this.f1494b = jVar;
        this.f1495c = qVar;
        this.f1496d = obj2;
        this.f1497e = th;
    }

    public static /* synthetic */ u b(u uVar, Object obj, j jVar, u3.q qVar, Object obj2, Throwable th, int i5, Object obj3) {
        if ((i5 & 1) != 0) {
            obj = uVar.f1493a;
        }
        if ((i5 & 2) != 0) {
            jVar = uVar.f1494b;
        }
        if ((i5 & 4) != 0) {
            qVar = uVar.f1495c;
        }
        if ((i5 & 8) != 0) {
            obj2 = uVar.f1496d;
        }
        if ((i5 & 16) != 0) {
            th = uVar.f1497e;
        }
        Throwable th2 = th;
        u3.q qVar2 = qVar;
        return uVar.a(obj, jVar, qVar2, obj2, th2);
    }

    public final u a(Object obj, j jVar, u3.q qVar, Object obj2, Throwable th) {
        return new u(obj, jVar, qVar, obj2, th);
    }

    public final boolean c() {
        return this.f1497e != null;
    }

    public final void d(l lVar, Throwable th) {
        j jVar = this.f1494b;
        if (jVar != null) {
            lVar.k(jVar, th);
        }
        u3.q qVar = this.f1495c;
        if (qVar != null) {
            lVar.l(qVar, th, this.f1493a);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return v3.n.a(this.f1493a, uVar.f1493a) && v3.n.a(this.f1494b, uVar.f1494b) && v3.n.a(this.f1495c, uVar.f1495c) && v3.n.a(this.f1496d, uVar.f1496d) && v3.n.a(this.f1497e, uVar.f1497e);
    }

    public int hashCode() {
        Object obj = this.f1493a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        j jVar = this.f1494b;
        int iHashCode2 = (iHashCode + (jVar == null ? 0 : jVar.hashCode())) * 31;
        u3.q qVar = this.f1495c;
        int iHashCode3 = (iHashCode2 + (qVar == null ? 0 : qVar.hashCode())) * 31;
        Object obj2 = this.f1496d;
        int iHashCode4 = (iHashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.f1497e;
        return iHashCode4 + (th != null ? th.hashCode() : 0);
    }

    public String toString() {
        return "CompletedContinuation(result=" + this.f1493a + ", cancelHandler=" + this.f1494b + ", onCancellation=" + this.f1495c + ", idempotentResume=" + this.f1496d + ", cancelCause=" + this.f1497e + ')';
    }

    public /* synthetic */ u(Object obj, j jVar, u3.q qVar, Object obj2, Throwable th, int i5, v3.h hVar) {
        this(obj, (i5 & 2) != 0 ? null : jVar, (i5 & 4) != 0 ? null : qVar, (i5 & 8) != 0 ? null : obj2, (i5 & 16) != 0 ? null : th);
    }
}
