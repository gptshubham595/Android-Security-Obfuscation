package s;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class f extends p3.h implements o3.e {

    /* renamed from: f, reason: collision with root package name */
    public static final f f2753f;

    /* renamed from: g, reason: collision with root package name */
    public static final f f2754g;

    /* renamed from: h, reason: collision with root package name */
    public static final f f2755h;

    /* renamed from: i, reason: collision with root package name */
    public static final f f2756i;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f2757e;

    static {
        int i4 = 2;
        f2753f = new f(i4, 0);
        f2754g = new f(i4, 1);
        f2755h = new f(i4, 2);
        f2756i = new f(i4, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f(int i4, int i5) {
        super(i4);
        this.f2757e = i5;
    }

    @Override // o3.e
    public final Object g(Object obj, Object obj2) {
        switch (this.f2757e) {
            case 0:
                v.q qVar = (v.q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && qVar.y()) {
                    qVar.P();
                }
                break;
            case 1:
                v.q qVar2 = (v.q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && qVar2.y()) {
                    qVar2.P();
                }
                break;
            case 2:
                v.q qVar3 = (v.q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && qVar3.y()) {
                    qVar3.P();
                }
                break;
            default:
                v.q qVar4 = (v.q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && qVar4.y()) {
                    qVar4.P();
                }
                break;
        }
        return d3.n.f1059a;
    }
}
