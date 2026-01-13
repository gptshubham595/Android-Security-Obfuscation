package h0;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class x {
    private static final boolean a(v vVar) {
        return vVar.g() < vVar.f().length() - 1 && Character.isLetter(vVar.f().charAt(vVar.g())) && vVar.f().charAt(vVar.g() + 1) == '(';
    }

    private static final List b(v vVar) throws t {
        boolean z4;
        Integer numValueOf;
        ArrayList arrayList = new ArrayList();
        while (!vVar.c() && !vVar.h(':')) {
            if (vVar.h('*')) {
                v.b(vVar, 0, 1, null);
                z4 = true;
            } else {
                z4 = false;
            }
            Integer numValueOf2 = !vVar.h('@') ? Integer.valueOf(vVar.j("@") + 1) : null;
            v.b(vVar, 0, 1, null);
            int iJ = vVar.j("L,:");
            if (vVar.h('L')) {
                v.b(vVar, 0, 1, null);
                numValueOf = Integer.valueOf(vVar.j(",:"));
            } else {
                numValueOf = null;
            }
            arrayList.add(new p(numValueOf2 != null ? numValueOf2.intValue() : -1, iJ, numValueOf != null ? numValueOf.intValue() : -1, z4));
            if (vVar.h(',')) {
                v.b(vVar, 0, 1, null);
            }
        }
        v.b(vVar, 0, 1, null);
        return arrayList;
    }

    private static final List c(v vVar) throws NumberFormatException, t {
        String strG;
        vVar.a(2);
        ArrayList arrayList = new ArrayList();
        boolean z4 = false;
        while (!vVar.c() && !vVar.h(')')) {
            if (vVar.h('!')) {
                v.b(vVar, 0, 1, null);
                String strK = vVar.k("!,)");
                if (strK.length() != 0) {
                    int i5 = Integer.parseInt(strK);
                    int i6 = 0;
                    while (i5 > 0) {
                        int size = arrayList.size();
                        int i7 = 0;
                        while (true) {
                            if (i7 >= size) {
                                arrayList.add(new s(i6, null, null, 6, null));
                                i5--;
                                break;
                            }
                            if (((s) arrayList.get(i7)).a() == i6) {
                                i6++;
                                break;
                            }
                            i7++;
                        }
                    }
                } else {
                    z4 = true;
                }
            } else {
                int iJ = vVar.j("!:,)");
                if (vVar.h(':')) {
                    v.b(vVar, 0, 1, null);
                    strG = g(vVar.k("!,)"));
                } else {
                    strG = null;
                }
                if (z4) {
                    int i8 = 0;
                    while (i8 < iJ) {
                        int size2 = arrayList.size();
                        int i9 = 0;
                        while (true) {
                            if (i9 >= size2) {
                                arrayList.add(new s(i8, null, null, 6, null));
                                break;
                            }
                            if (((s) arrayList.get(i9)).a() == i8) {
                                i8++;
                                break;
                            }
                            i9++;
                        }
                    }
                    z4 = false;
                }
                arrayList.add(new s(iJ, null, strG, 2, null));
            }
            if (vVar.h(',')) {
                v.b(vVar, 0, 1, null);
            }
        }
        vVar.e(')');
        v.b(vVar, 0, 1, null);
        return arrayList;
    }

    private static final List d(v vVar) throws t {
        String strG;
        vVar.a(2);
        ArrayList arrayList = new ArrayList();
        while (!vVar.c() && !vVar.h(')')) {
            String strK = vVar.k(":,)");
            if (vVar.h(':')) {
                v.b(vVar, 0, 1, null);
                strG = g(vVar.k(",)"));
            } else {
                strG = null;
            }
            arrayList.add(new s(arrayList.size(), strK, strG));
            if (vVar.h(',')) {
                v.b(vVar, 0, 1, null);
            }
        }
        vVar.e(')');
        v.b(vVar, 0, 1, null);
        return arrayList;
    }

    public static final w e(String str) {
        if (str.length() == 0) {
            return null;
        }
        try {
            return f(str);
        } catch (t e5) {
            d0.v.a(e5.getMessage(), e5);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final h0.w f(java.lang.String r13) throws java.lang.NumberFormatException, h0.t {
        /*
            h0.v r0 = new h0.v
            r0.<init>(r13)
            r1 = 67
            boolean r2 = r0.h(r1)
            r3 = 40
            r4 = 41
            r5 = 1
            r6 = 0
            r7 = 0
            if (r2 == 0) goto L3d
            h0.v.b(r0, r6, r5, r7)
            boolean r1 = r0.h(r1)
            if (r1 == 0) goto L22
            h0.v.b(r0, r6, r5, r7)
            r1 = r5
            goto L23
        L22:
            r1 = r6
        L23:
            boolean r2 = r0.h(r3)
            if (r2 == 0) goto L3a
            h0.v.b(r0, r6, r5, r7)
            java.lang.String r2 = ")"
            java.lang.String r2 = r0.k(r2)
            r0.e(r4)
            h0.v.b(r0, r6, r5, r7)
            r8 = r5
            goto L40
        L3a:
            r8 = r5
        L3b:
            r2 = r7
            goto L40
        L3d:
            r1 = r6
            r8 = r1
            goto L3b
        L40:
            java.util.List r10 = j3.q.k()
        L44:
            boolean r11 = a(r0)
            if (r11 == 0) goto L9b
            char r11 = r0.d()
            r12 = 78
            if (r11 == r12) goto L96
            r12 = 80
            if (r11 == r12) goto L91
            r11 = 2
            r0.a(r11)
            r11 = r6
        L5b:
            if (r11 > 0) goto L6b
            boolean r12 = r0.h(r4)
            if (r12 != 0) goto L64
            goto L6b
        L64:
            r0.e(r4)
            h0.v.b(r0, r6, r5, r7)
            goto L44
        L6b:
            boolean r12 = r0.c()
            if (r12 != 0) goto L86
            boolean r12 = r0.h(r3)
            if (r12 == 0) goto L7a
            int r11 = r11 + 1
            goto L82
        L7a:
            boolean r12 = r0.h(r4)
            if (r12 == 0) goto L82
            int r11 = r11 + (-1)
        L82:
            h0.v.b(r0, r6, r5, r7)
            goto L5b
        L86:
            java.lang.String r1 = "unexpected end"
            r0.m(r1)
            i3.f r0 = new i3.f
            r0.<init>()
            throw r0
        L91:
            java.util.List r10 = c(r0)
            goto L44
        L96:
            java.util.List r10 = d(r0)
            goto L44
        L9b:
            java.util.List r3 = j3.q.k()
            r4 = 58
            boolean r4 = r0.h(r4)
            if (r4 != 0) goto Lac
            java.util.List r3 = b(r0)
            goto Laf
        Lac:
            h0.v.b(r0, r6, r5, r7)
        Laf:
            java.lang.String r4 = "#"
            java.lang.String r4 = r0.k(r4)
            int r11 = r4.length()
            if (r11 <= 0) goto Lbc
            goto Lbd
        Lbc:
            r4 = r7
        Lbd:
            r11 = 35
            boolean r11 = r0.h(r11)
            if (r11 == 0) goto Lcc
            h0.v.b(r0, r6, r5, r7)
            java.lang.String r7 = r0.l()
        Lcc:
            r5 = r4
            r4 = r2
            r2 = r8
            r8 = r3
            r3 = r1
            h0.w r1 = new h0.w
            r9 = r13
            r6 = r10
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: h0.x.f(java.lang.String):h0.w");
    }

    private static final String g(String str) {
        return b4.e.r(str, "c#", "androidx.compose.", false, 4, null);
    }
}
