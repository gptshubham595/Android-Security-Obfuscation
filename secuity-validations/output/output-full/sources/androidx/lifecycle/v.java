package androidx.lifecycle;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    public p f230a;

    /* renamed from: b, reason: collision with root package name */
    public s f231b;

    public final void a(u uVar, o oVar) {
        p pVarA = oVar.a();
        p pVar = this.f230a;
        p3.g.e(pVar, "state1");
        if (pVarA.compareTo(pVar) < 0) {
            pVar = pVarA;
        }
        this.f230a = pVar;
        this.f231b.b(uVar, oVar);
        this.f230a = pVarA;
    }
}
