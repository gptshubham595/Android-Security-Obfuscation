package s;

import java.util.ArrayList;
import java.util.List;
import z0.m0;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class o extends p3.h implements o3.e {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f2775e = 0;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f2776f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f2777g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f2778h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f2779i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f2780j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f2781k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(int i4, o3.e eVar, o3.e eVar2, o3.e eVar3, t.b bVar, o3.e eVar4) {
        super(2);
        d0.f fVar = b3.c.f584a;
        this.f2776f = i4;
        this.f2777g = eVar;
        this.f2778h = eVar2;
        this.f2779i = eVar3;
        this.f2781k = bVar;
        this.f2780j = eVar4;
    }

    @Override // o3.e
    public final Object g(Object obj, Object obj2) {
        Integer num;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        int i4;
        i iVar;
        Object obj7;
        ArrayList arrayList;
        Integer numValueOf;
        int iD;
        int iC;
        Object obj8;
        Object obj9;
        int i5;
        int iD2;
        int iD3;
        int i6 = this.f2775e;
        d3.n nVar = d3.n.f1059a;
        int i7 = this.f2776f;
        w1.i iVar2 = w1.i.f3639d;
        Object obj10 = this.f2780j;
        Object obj11 = this.f2779i;
        Object obj12 = this.f2778h;
        Object obj13 = this.f2777g;
        Object obj14 = this.f2781k;
        switch (i6) {
            case 0:
                v.q qVar = (v.q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && qVar.y()) {
                    qVar.P();
                } else {
                    d0.f fVar = b3.c.f584a;
                    s.b(this.f2776f, (o3.e) obj13, (o3.e) obj12, (o3.e) obj11, (t.b) obj14, (o3.e) obj10, qVar, 0);
                }
                return nVar;
            case 1:
                v.q qVar2 = (v.q) obj;
                m0 m0Var = (m0) obj12;
                if ((((Number) obj2).intValue() & 3) == 2 && qVar2.y()) {
                    qVar2.P();
                } else {
                    m.s sVar = (m.s) obj13;
                    float fG = ((ArrayList) obj11).isEmpty() ? m0Var.G(sVar.b(m0Var)) : m0Var.G(i7);
                    float fG2 = (((ArrayList) obj10).isEmpty() || (num = (Integer) obj14) == null) ? m0Var.G(sVar.c(m0Var)) : m0Var.G(num.intValue());
                    w1.i layoutDirection = m0Var.getLayoutDirection();
                    float fG3 = layoutDirection == iVar2 ? m0Var.G(sVar.d(m0Var, layoutDirection)) : m0Var.G(sVar.a(m0Var, layoutDirection));
                    w1.i layoutDirection2 = m0Var.getLayoutDirection();
                    b3.c.f584a.f(new m.o(fG3, fG, layoutDirection2 == iVar2 ? m0Var.G(sVar.a(m0Var, layoutDirection2)) : m0Var.G(sVar.d(m0Var, layoutDirection2)), fG2), qVar2, 0);
                }
                return nVar;
            default:
                m0 m0Var2 = (m0) obj;
                long j4 = ((w1.a) obj2).f3628a;
                m.s sVar2 = (m.s) obj14;
                int iF = w1.a.f(j4);
                int iE = w1.a.e(j4);
                long jA = w1.a.a(j4);
                List listN = m0Var2.N(t.f2813d, (o3.e) obj13);
                ArrayList arrayList2 = new ArrayList(listN.size());
                int size = listN.size();
                for (int i8 = 0; i8 < size; i8++) {
                    arrayList2.add(((z0.y) listN.get(i8)).c(jA));
                }
                int i9 = 1;
                if (arrayList2.isEmpty()) {
                    obj4 = obj10;
                    obj3 = null;
                } else {
                    obj3 = arrayList2.get(0);
                    int i10 = ((z0.d0) obj3).f3854e;
                    int iS = e3.n.S(arrayList2);
                    if (1 <= iS) {
                        while (true) {
                            Object obj15 = arrayList2.get(i9);
                            obj4 = obj10;
                            int i11 = ((z0.d0) obj15).f3854e;
                            if (i10 < i11) {
                                i10 = i11;
                                obj3 = obj15;
                            }
                            if (i9 != iS) {
                                i9++;
                                obj10 = obj4;
                            }
                        }
                    } else {
                        obj4 = obj10;
                    }
                }
                z0.d0 d0Var = (z0.d0) obj3;
                int i12 = d0Var != null ? d0Var.f3854e : 0;
                List listN2 = m0Var2.N(t.f2815f, (o3.e) obj12);
                ArrayList arrayList3 = new ArrayList(listN2.size());
                int size2 = listN2.size();
                int i13 = 0;
                while (i13 < size2) {
                    arrayList3.add(((z0.y) listN2.get(i13)).c(w1.b.f((-sVar2.d(m0Var2, m0Var2.getLayoutDirection())) - sVar2.a(m0Var2, m0Var2.getLayoutDirection()), -sVar2.c(m0Var2), jA)));
                    i13++;
                    i12 = i12;
                    listN2 = listN2;
                    obj11 = obj11;
                }
                int i14 = i12;
                Object obj16 = obj11;
                if (arrayList3.isEmpty()) {
                    obj5 = null;
                } else {
                    obj5 = arrayList3.get(0);
                    int i15 = ((z0.d0) obj5).f3854e;
                    int iS2 = e3.n.S(arrayList3);
                    if (1 <= iS2) {
                        Object obj17 = obj5;
                        int i16 = i15;
                        int i17 = 1;
                        while (true) {
                            Object obj18 = arrayList3.get(i17);
                            int i18 = ((z0.d0) obj18).f3854e;
                            if (i16 < i18) {
                                obj17 = obj18;
                                i16 = i18;
                            }
                            if (i17 != iS2) {
                                i17++;
                            } else {
                                obj5 = obj17;
                            }
                        }
                    }
                }
                z0.d0 d0Var2 = (z0.d0) obj5;
                int i19 = d0Var2 != null ? d0Var2.f3854e : 0;
                if (arrayList3.isEmpty()) {
                    i4 = i19;
                    obj6 = null;
                } else {
                    obj6 = arrayList3.get(0);
                    int i20 = ((z0.d0) obj6).f3853d;
                    int iS3 = e3.n.S(arrayList3);
                    if (1 <= iS3) {
                        Object obj19 = obj6;
                        int i21 = i20;
                        int i22 = 1;
                        while (true) {
                            Object obj20 = arrayList3.get(i22);
                            i4 = i19;
                            int i23 = ((z0.d0) obj20).f3853d;
                            if (i21 < i23) {
                                i21 = i23;
                                obj19 = obj20;
                            }
                            if (i22 != iS3) {
                                i22++;
                                i19 = i4;
                            } else {
                                obj6 = obj19;
                            }
                        }
                    } else {
                        i4 = i19;
                    }
                }
                z0.d0 d0Var3 = (z0.d0) obj6;
                int i24 = d0Var3 != null ? d0Var3.f3853d : 0;
                List listN3 = m0Var2.N(t.f2816g, (o3.e) obj16);
                ArrayList arrayList4 = new ArrayList(listN3.size());
                int size3 = listN3.size();
                int i25 = 0;
                while (i25 < size3) {
                    int i26 = i24;
                    List list = listN3;
                    ArrayList arrayList5 = arrayList3;
                    int i27 = size3;
                    z0.d0 d0VarC = ((z0.y) listN3.get(i25)).c(w1.b.f((-sVar2.d(m0Var2, m0Var2.getLayoutDirection())) - sVar2.a(m0Var2, m0Var2.getLayoutDirection()), -sVar2.c(m0Var2), jA));
                    if (d0VarC.f3854e == 0 || d0VarC.f3853d == 0) {
                        d0VarC = null;
                    }
                    if (d0VarC != null) {
                        arrayList4.add(d0VarC);
                    }
                    i25++;
                    listN3 = list;
                    i24 = i26;
                    arrayList3 = arrayList5;
                    size3 = i27;
                }
                int i28 = i24;
                ArrayList arrayList6 = arrayList3;
                if (arrayList4.isEmpty()) {
                    iVar = null;
                } else {
                    if (arrayList4.isEmpty()) {
                        obj8 = null;
                    } else {
                        obj8 = arrayList4.get(0);
                        int i29 = ((z0.d0) obj8).f3853d;
                        int iS4 = e3.n.S(arrayList4);
                        if (1 <= iS4) {
                            Object obj21 = obj8;
                            int i30 = i29;
                            int i31 = 1;
                            while (true) {
                                Object obj22 = arrayList4.get(i31);
                                int i32 = ((z0.d0) obj22).f3853d;
                                if (i30 < i32) {
                                    obj21 = obj22;
                                    i30 = i32;
                                }
                                if (i31 != iS4) {
                                    i31++;
                                } else {
                                    obj8 = obj21;
                                }
                            }
                        }
                    }
                    p3.g.b(obj8);
                    int i33 = ((z0.d0) obj8).f3853d;
                    if (arrayList4.isEmpty()) {
                        i5 = i33;
                        obj9 = null;
                    } else {
                        obj9 = arrayList4.get(0);
                        int i34 = ((z0.d0) obj9).f3854e;
                        int iS5 = e3.n.S(arrayList4);
                        if (1 <= iS5) {
                            Object obj23 = obj9;
                            int i35 = i34;
                            int i36 = 1;
                            while (true) {
                                Object obj24 = arrayList4.get(i36);
                                i5 = i33;
                                int i37 = ((z0.d0) obj24).f3854e;
                                if (i35 < i37) {
                                    i35 = i37;
                                    obj23 = obj24;
                                }
                                if (i36 != iS5) {
                                    i36++;
                                    i33 = i5;
                                } else {
                                    obj9 = obj23;
                                }
                            }
                        } else {
                            i5 = i33;
                        }
                    }
                    p3.g.b(obj9);
                    int i38 = ((z0.d0) obj9).f3854e;
                    if (i7 != 0) {
                        if (i7 != 2 && i7 != 3) {
                            iD2 = (iF - i5) / 2;
                        } else if (m0Var2.getLayoutDirection() == iVar2) {
                            iD3 = m0Var2.d(s.f2812a);
                            iD2 = (iF - iD3) - i5;
                        } else {
                            iD2 = m0Var2.d(s.f2812a);
                        }
                        iVar = new i(iD2, i38);
                    } else if (m0Var2.getLayoutDirection() == iVar2) {
                        iD2 = m0Var2.d(s.f2812a);
                        iVar = new i(iD2, i38);
                    } else {
                        iD3 = m0Var2.d(s.f2812a);
                        iD2 = (iF - iD3) - i5;
                        iVar = new i(iD2, i38);
                    }
                }
                List listN4 = m0Var2.N(t.f2817h, new d0.f(-2146438447, true, new c1.a(4, (o3.e) obj4)));
                ArrayList arrayList7 = new ArrayList(listN4.size());
                int size4 = listN4.size();
                for (int i39 = 0; i39 < size4; i39++) {
                    arrayList7.add(((z0.y) listN4.get(i39)).c(jA));
                }
                if (arrayList7.isEmpty()) {
                    arrayList = arrayList7;
                    obj7 = null;
                } else {
                    obj7 = arrayList7.get(0);
                    int i40 = ((z0.d0) obj7).f3854e;
                    int iS6 = e3.n.S(arrayList7);
                    if (1 <= iS6) {
                        int i41 = 1;
                        while (true) {
                            Object obj25 = arrayList7.get(i41);
                            arrayList = arrayList7;
                            int i42 = ((z0.d0) obj25).f3854e;
                            if (i40 < i42) {
                                i40 = i42;
                                obj7 = obj25;
                            }
                            if (i41 != iS6) {
                                i41++;
                                arrayList7 = arrayList;
                            }
                        }
                    } else {
                        arrayList = arrayList7;
                    }
                }
                z0.d0 d0Var4 = (z0.d0) obj7;
                Integer numValueOf2 = d0Var4 != null ? Integer.valueOf(d0Var4.f3854e) : null;
                if (iVar != null) {
                    int i43 = iVar.f2764b;
                    if (numValueOf2 == null || i7 == 3) {
                        iD = m0Var2.d(s.f2812a) + i43;
                        iC = sVar2.c(m0Var2);
                    } else {
                        iD = numValueOf2.intValue() + i43;
                        iC = m0Var2.d(s.f2812a);
                    }
                    numValueOf = Integer.valueOf(iC + iD);
                } else {
                    numValueOf = null;
                }
                int iIntValue = i4 != 0 ? i4 + (numValueOf != null ? numValueOf.intValue() : numValueOf2 != null ? numValueOf2.intValue() : sVar2.c(m0Var2)) : 0;
                d0.f fVar2 = b3.c.f584a;
                ArrayList arrayList8 = arrayList;
                List listN5 = m0Var2.N(t.f2814e, new d0.f(-1213360416, true, new o((m.s) obj14, m0Var2, arrayList2, i14, arrayList8, numValueOf2)));
                ArrayList arrayList9 = new ArrayList(listN5.size());
                int size5 = listN5.size();
                for (int i44 = 0; i44 < size5; i44++) {
                    arrayList9.add(((z0.y) listN5.get(i44)).c(jA));
                }
                return m0Var2.f(iF, iE, e3.v.f1131d, new q(arrayList9, arrayList2, arrayList6, arrayList8, iVar, iF, i28, (m.s) obj14, m0Var2, iE, iIntValue, numValueOf2, arrayList4, numValueOf));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(m.s sVar, m0 m0Var, ArrayList arrayList, int i4, ArrayList arrayList2, Integer num) {
        super(2);
        d0.f fVar = b3.c.f584a;
        this.f2777g = sVar;
        this.f2778h = m0Var;
        this.f2779i = arrayList;
        this.f2776f = i4;
        this.f2780j = arrayList2;
        this.f2781k = num;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(o3.e eVar, o3.e eVar2, o3.e eVar3, int i4, m.s sVar, o3.e eVar4) {
        super(2);
        d0.f fVar = b3.c.f584a;
        this.f2777g = eVar;
        this.f2778h = eVar2;
        this.f2779i = eVar3;
        this.f2776f = i4;
        this.f2781k = sVar;
        this.f2780j = eVar4;
    }
}
