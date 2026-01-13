package z3;

/* loaded from: classes.dex */
public final class k extends j3.c {

    /* renamed from: g, reason: collision with root package name */
    public c f4025g;

    /* renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f4026h;

    /* renamed from: i, reason: collision with root package name */
    public int f4027i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ c f4028j;

    /* renamed from: k, reason: collision with root package name */
    public Object f4029k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(c cVar, h3.d dVar) {
        super(dVar);
        this.f4028j = cVar;
    }

    @Override // j3.a
    public final Object l(Object obj) {
        this.f4026h = obj;
        this.f4027i |= Integer.MIN_VALUE;
        return this.f4028j.b(null, this);
    }
}
