package i1;

import java.util.ArrayList;
import java.util.List;
import n0.y;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class q extends p3.h implements o3.e {

    /* renamed from: f, reason: collision with root package name */
    public static final q f1685f;

    /* renamed from: g, reason: collision with root package name */
    public static final q f1686g;

    /* renamed from: h, reason: collision with root package name */
    public static final q f1687h;

    /* renamed from: i, reason: collision with root package name */
    public static final q f1688i;

    /* renamed from: j, reason: collision with root package name */
    public static final q f1689j;

    /* renamed from: k, reason: collision with root package name */
    public static final q f1690k;

    /* renamed from: l, reason: collision with root package name */
    public static final q f1691l;

    /* renamed from: m, reason: collision with root package name */
    public static final q f1692m;

    /* renamed from: n, reason: collision with root package name */
    public static final q f1693n;

    /* renamed from: o, reason: collision with root package name */
    public static final q f1694o;

    /* renamed from: p, reason: collision with root package name */
    public static final q f1695p;

    /* renamed from: q, reason: collision with root package name */
    public static final q f1696q;

    /* renamed from: r, reason: collision with root package name */
    public static final q f1697r;

    /* renamed from: s, reason: collision with root package name */
    public static final q f1698s;

    /* renamed from: t, reason: collision with root package name */
    public static final q f1699t;

    /* renamed from: u, reason: collision with root package name */
    public static final q f1700u;

    /* renamed from: v, reason: collision with root package name */
    public static final q f1701v;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f1702e;

    static {
        int i4 = 2;
        f1685f = new q(i4, 0);
        f1686g = new q(i4, 1);
        f1687h = new q(i4, 2);
        f1688i = new q(i4, 3);
        f1689j = new q(i4, 4);
        f1690k = new q(i4, 5);
        f1691l = new q(i4, 6);
        f1692m = new q(i4, 7);
        f1693n = new q(i4, 8);
        f1694o = new q(i4, 9);
        f1695p = new q(i4, 10);
        f1696q = new q(i4, 11);
        f1697r = new q(i4, 12);
        f1698s = new q(i4, 13);
        f1699t = new q(i4, 14);
        f1700u = new q(i4, 15);
        f1701v = new q(i4, 16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q(int i4, int i5) {
        super(i4);
        this.f1702e = i5;
    }

    @Override // o3.e
    public final Object g(Object obj, Object obj2) {
        String str;
        d3.c cVar;
        switch (this.f1702e) {
            case 0:
                return (i0.d) obj;
            case 1:
                List list = (List) obj;
                List list2 = (List) obj2;
                if (list == null) {
                    return list2;
                }
                ArrayList arrayList = new ArrayList(list);
                arrayList.addAll(list2);
                return arrayList;
            case 2:
                return (i0.m) obj;
            case 3:
                return (d3.n) obj;
            case 4:
                return (d3.n) obj;
            case 5:
                return (d3.n) obj;
            case 6:
                throw new IllegalStateException("merge function called on unmergeable property PaneTitle.");
            case 7:
                throw null;
            case 8:
                return (y) obj;
            case 9:
                return (String) obj;
            case 10:
                List list3 = (List) obj;
                List list4 = (List) obj2;
                if (list3 == null) {
                    return list4;
                }
                ArrayList arrayList2 = new ArrayList(list3);
                arrayList2.addAll(list4);
                return arrayList2;
            case 11:
                Float f4 = (Float) obj;
                ((Number) obj2).floatValue();
                return f4;
            case 12:
                return (String) obj;
            case 13:
                Boolean bool = (Boolean) obj;
                ((Boolean) obj2).booleanValue();
                return bool;
            case 14:
                a aVar = (a) obj;
                a aVar2 = (a) obj2;
                if (aVar == null || (str = aVar.f1630a) == null) {
                    str = aVar2.f1630a;
                }
                if (aVar == null || (cVar = aVar.f1631b) == null) {
                    cVar = aVar2.f1631b;
                }
                return new a(str, cVar);
            case 15:
                return obj == null ? obj2 : obj;
            default:
                m mVar = (m) obj2;
                Object objValueOf = Float.valueOf(0.0f);
                i iVar = ((m) obj).f1674d;
                u uVar = r.f1721s;
                Object objG = iVar.f1665d.g(uVar);
                if (objG == null) {
                    objG = objValueOf;
                }
                float fFloatValue = ((Number) objG).floatValue();
                Object objG2 = mVar.f1674d.f1665d.g(uVar);
                if (objG2 != null) {
                    objValueOf = objG2;
                }
                return Integer.valueOf(Float.compare(fFloatValue, ((Number) objValueOf).floatValue()));
        }
    }
}
