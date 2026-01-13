package f0;

import b1.s1;
import java.util.HashMap;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class y {

    /* renamed from: a, reason: collision with root package name */
    public final o3.c f1228a;

    /* renamed from: b, reason: collision with root package name */
    public Object f1229b;

    /* renamed from: c, reason: collision with root package name */
    public i.a0 f1230c;

    /* renamed from: j, reason: collision with root package name */
    public int f1237j;

    /* renamed from: d, reason: collision with root package name */
    public int f1231d = -1;

    /* renamed from: e, reason: collision with root package name */
    public final i.f0 f1232e = o1.b.g();

    /* renamed from: f, reason: collision with root package name */
    public final i.f0 f1233f = new i.f0();

    /* renamed from: g, reason: collision with root package name */
    public final i.g0 f1234g = new i.g0();

    /* renamed from: h, reason: collision with root package name */
    public final x.e f1235h = new x.e(new v.e0[16]);

    /* renamed from: i, reason: collision with root package name */
    public final x f1236i = new x(0, this);

    /* renamed from: k, reason: collision with root package name */
    public final i.f0 f1238k = o1.b.g();

    /* renamed from: l, reason: collision with root package name */
    public final HashMap f1239l = new HashMap();

    public y(o3.c cVar) {
        this.f1228a = cVar;
    }

    public final void a(s1 s1Var, o oVar, o3.a aVar) {
        Object obj;
        int i4;
        boolean z4;
        Object obj2;
        int i5;
        int i6;
        int i7;
        Object obj3 = this.f1229b;
        i.a0 a0Var = this.f1230c;
        int i8 = this.f1231d;
        this.f1229b = s1Var;
        this.f1230c = (i.a0) this.f1233f.g(s1Var);
        if (this.f1231d == -1) {
            this.f1231d = Long.hashCode(p.k().g());
        }
        x xVar = this.f1236i;
        x.e eVarH = v.y.h();
        boolean z5 = true;
        try {
            eVarH.b(xVar);
            v.h(oVar, aVar);
            eVarH.k(eVarH.f3743f - 1);
            Object obj4 = this.f1229b;
            p3.g.b(obj4);
            int i9 = this.f1231d;
            i.a0 a0Var2 = this.f1230c;
            if (a0Var2 != null) {
                long[] jArr = a0Var2.f1459a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i10 = 0;
                    while (true) {
                        long j4 = jArr[i10];
                        if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i11 = 8;
                            int i12 = 8 - ((~(i10 - length)) >>> 31);
                            z4 = z5;
                            int i13 = 0;
                            while (i13 < i12) {
                                if ((j4 & 255) < 128) {
                                    int i14 = (i10 << 3) + i13;
                                    i7 = i11;
                                    Object obj5 = a0Var2.f1460b[i14];
                                    i6 = i13;
                                    boolean z6 = a0Var2.f1461c[i14] != i9 ? z4 : false;
                                    if (z6) {
                                        i5 = i9;
                                        i.f0 f0Var = this.f1232e;
                                        o1.b.r(f0Var, obj5, obj4);
                                        obj2 = obj4;
                                        if ((obj5 instanceof v.e0) && !f0Var.c(obj5)) {
                                            o1.b.s(this.f1238k, obj5);
                                            this.f1239l.remove(obj5);
                                        }
                                    } else {
                                        obj2 = obj4;
                                        i5 = i9;
                                    }
                                    if (z6) {
                                        a0Var2.g(i14);
                                    }
                                } else {
                                    obj2 = obj4;
                                    i5 = i9;
                                    i6 = i13;
                                    i7 = i11;
                                }
                                j4 >>= i7;
                                i13 = i6 + 1;
                                i11 = i7;
                                i9 = i5;
                                obj4 = obj2;
                            }
                            obj = obj4;
                            i4 = i9;
                            if (i12 != i11) {
                                break;
                            }
                        } else {
                            obj = obj4;
                            i4 = i9;
                            z4 = z5;
                        }
                        if (i10 == length) {
                            break;
                        }
                        i10++;
                        z5 = z4;
                        i9 = i4;
                        obj4 = obj;
                    }
                }
            }
            this.f1229b = obj3;
            this.f1230c = a0Var;
            this.f1231d = i8;
        } catch (Throwable th) {
            eVarH.k(eVarH.f3743f - 1);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x0278 A[PHI: r12
      0x0278: PHI (r12v46 boolean) = (r12v45 boolean), (r12v47 boolean) binds: [B:103:0x024d, B:111:0x0276] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:168:0x03b1 A[PHI: r12
      0x03b1: PHI (r12v28 boolean) = (r12v27 boolean), (r12v29 boolean) binds: [B:159:0x0386, B:167:0x03af] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0473 A[PHI: r12
      0x0473: PHI (r12v15 boolean) = (r12v14 boolean), (r12v16 boolean) binds: [B:193:0x044c, B:201:0x0471] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0481  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x04dc A[EDGE_INSN: B:226:0x04dc->B:306:0x04e5 BREAK  A[LOOP:18: B:216:0x04ab->B:227:0x04de], PHI: r12
      0x04dc: PHI (r12v5 boolean) = (r12v4 boolean), (r12v6 boolean) binds: [B:217:0x04b5, B:225:0x04da] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0130 A[PHI: r31
      0x0130: PHI (r31v13 boolean) = (r31v12 boolean), (r31v14 boolean) binds: [B:44:0x0105, B:53:0x012e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0203 A[PHI: r12
      0x0203: PHI (r12v56 boolean) = (r12v55 boolean), (r12v57 boolean) binds: [B:79:0x01d8, B:87:0x0201] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0213  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean b(java.util.Set r45) {
        /*
            Method dump skipped, instructions count: 1476
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f0.y.b(java.util.Set):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c(java.lang.Object r21, int r22, java.lang.Object r23, i.a0 r24) {
        /*
            r20 = this;
            r0 = r20
            r1 = r21
            r2 = r22
            r3 = r24
            int r4 = r0.f1237j
            if (r4 <= 0) goto Le
            goto La4
        Le:
            int r4 = r3.c(r1)
            if (r4 >= 0) goto L17
            int r4 = ~r4
            r6 = -1
            goto L1b
        L17:
            int[] r6 = r3.f1461c
            r6 = r6[r4]
        L1b:
            java.lang.Object[] r7 = r3.f1460b
            r7[r4] = r1
            int[] r3 = r3.f1461c
            r3[r4] = r2
            boolean r3 = r1 instanceof v.e0
            r4 = 2
            if (r3 == 0) goto L90
            if (r6 == r2) goto L90
            r2 = r1
            v.e0 r2 = (v.e0) r2
            v.d0 r2 = r2.h()
            java.util.HashMap r3 = r0.f1239l
            java.lang.Object r7 = r2.f3176f
            r3.put(r1, r7)
            i.a0 r2 = r2.f3175e
            i.f0 r3 = r0.f1238k
            o1.b.s(r3, r1)
            java.lang.Object[] r7 = r2.f1460b
            long[] r2 = r2.f1459a
            int r8 = r2.length
            int r8 = r8 - r4
            if (r8 < 0) goto L90
            r10 = 0
        L48:
            r11 = r2[r10]
            long r13 = ~r11
            r15 = 7
            long r13 = r13 << r15
            long r13 = r13 & r11
            r15 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r13 = r13 & r15
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 == 0) goto L8b
            int r13 = r10 - r8
            int r13 = ~r13
            int r13 = r13 >>> 31
            r14 = 8
            int r13 = 8 - r13
            r15 = 0
        L62:
            if (r15 >= r13) goto L89
            r16 = 255(0xff, double:1.26E-321)
            long r16 = r11 & r16
            r18 = 128(0x80, double:6.3E-322)
            int r16 = (r16 > r18 ? 1 : (r16 == r18 ? 0 : -1))
            if (r16 >= 0) goto L85
            int r16 = r10 << 3
            int r16 = r16 + r15
            r16 = r7[r16]
            r9 = r16
            f0.c0 r9 = (f0.c0) r9
            boolean r5 = r9 instanceof f0.d0
            if (r5 == 0) goto L82
            r5 = r9
            f0.d0 r5 = (f0.d0) r5
            r5.f(r4)
        L82:
            o1.b.d(r3, r9, r1)
        L85:
            long r11 = r11 >> r14
            int r15 = r15 + 1
            goto L62
        L89:
            if (r13 != r14) goto L90
        L8b:
            if (r10 == r8) goto L90
            int r10 = r10 + 1
            goto L48
        L90:
            r2 = -1
            if (r6 != r2) goto La4
            boolean r2 = r1 instanceof f0.d0
            if (r2 == 0) goto L9d
            r2 = r1
            f0.d0 r2 = (f0.d0) r2
            r2.f(r4)
        L9d:
            i.f0 r2 = r0.f1232e
            r3 = r23
            o1.b.d(r2, r1, r3)
        La4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: f0.y.c(java.lang.Object, int, java.lang.Object, i.a0):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d() {
        /*
            Method dump skipped, instructions count: 260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f0.y.d():void");
    }
}
