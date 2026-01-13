package z3;

import b1.d1;
import w3.a1;
import w3.v0;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class s {

    /* renamed from: a, reason: collision with root package name */
    public static final b4.u f4054a = new b4.u("NO_VALUE", 0);

    /* renamed from: b, reason: collision with root package name */
    public static final b4.u f4055b = new b4.u("NONE", 0);

    /* renamed from: c, reason: collision with root package name */
    public static final b4.u f4056c = new b4.u("PENDING", 0);

    public static final b0 a(Object obj) {
        if (obj == null) {
            obj = a4.c.f64b;
        }
        return new b0(obj);
    }

    public static final void b(Object[] objArr, long j4, Object obj) {
        objArr[((int) j4) & (objArr.length - 1)] = obj;
    }

    public static final e c(e eVar) {
        return ((eVar instanceof z) || (eVar instanceof d)) ? eVar : new d(eVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0087, code lost:
    
        if (r1.b(r10, r0) == r5) goto L32;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0075 A[Catch: all -> 0x0036, TRY_LEAVE, TryCatch #1 {all -> 0x0036, blocks: (B:13:0x002f, B:24:0x0059, B:28:0x006d, B:30:0x0075, B:20:0x0048, B:23:0x004f), top: B:49:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r8v5, types: [y3.q] */
    /* JADX WARN: Type inference failed for: r8v7, types: [y3.q] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0087 -> B:14:0x0032). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object d(z3.f r7, y3.o r8, boolean r9, j3.c r10) throws java.lang.Throwable {
        /*
            boolean r0 = r10 instanceof z3.g
            if (r0 == 0) goto L13
            r0 = r10
            z3.g r0 = (z3.g) r0
            int r1 = r0.f4014l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f4014l = r1
            goto L18
        L13:
            z3.g r0 = new z3.g
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.f4013k
            int r1 = r0.f4014l
            r2 = 0
            r3 = 2
            r4 = 1
            i3.a r5 = i3.a.f1753d
            if (r1 == 0) goto L4c
            if (r1 == r4) goto L40
            if (r1 != r3) goto L38
            boolean r9 = r0.f4012j
            y3.b r7 = r0.f4011i
            y3.q r8 = r0.f4010h
            z3.f r1 = r0.f4009g
            r3.a.M(r10)     // Catch: java.lang.Throwable -> L36
        L32:
            r6 = r1
            r1 = r7
            r7 = r6
            goto L59
        L36:
            r7 = move-exception
            goto L92
        L38:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L40:
            boolean r9 = r0.f4012j
            y3.b r7 = r0.f4011i
            y3.q r8 = r0.f4010h
            z3.f r1 = r0.f4009g
            r3.a.M(r10)     // Catch: java.lang.Throwable -> L36
            goto L6d
        L4c:
            r3.a.M(r10)
            y3.c r10 = r8.f3819g     // Catch: java.lang.Throwable -> L36
            r10.getClass()     // Catch: java.lang.Throwable -> L36
            y3.b r1 = new y3.b     // Catch: java.lang.Throwable -> L36
            r1.<init>(r10)     // Catch: java.lang.Throwable -> L36
        L59:
            r0.f4009g = r7     // Catch: java.lang.Throwable -> L36
            r0.f4010h = r8     // Catch: java.lang.Throwable -> L36
            r0.f4011i = r1     // Catch: java.lang.Throwable -> L36
            r0.f4012j = r9     // Catch: java.lang.Throwable -> L36
            r0.f4014l = r4     // Catch: java.lang.Throwable -> L36
            java.lang.Object r10 = r1.b(r0)     // Catch: java.lang.Throwable -> L36
            if (r10 != r5) goto L6a
            goto L89
        L6a:
            r6 = r1
            r1 = r7
            r7 = r6
        L6d:
            java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch: java.lang.Throwable -> L36
            boolean r10 = r10.booleanValue()     // Catch: java.lang.Throwable -> L36
            if (r10 == 0) goto L8a
            java.lang.Object r10 = r7.c()     // Catch: java.lang.Throwable -> L36
            r0.f4009g = r1     // Catch: java.lang.Throwable -> L36
            r0.f4010h = r8     // Catch: java.lang.Throwable -> L36
            r0.f4011i = r7     // Catch: java.lang.Throwable -> L36
            r0.f4012j = r9     // Catch: java.lang.Throwable -> L36
            r0.f4014l = r3     // Catch: java.lang.Throwable -> L36
            java.lang.Object r10 = r1.b(r10, r0)     // Catch: java.lang.Throwable -> L36
            if (r10 != r5) goto L32
        L89:
            return r5
        L8a:
            if (r9 == 0) goto L8f
            r8.a(r2)
        L8f:
            d3.n r7 = d3.n.f1059a
            return r7
        L92:
            throw r7     // Catch: java.lang.Throwable -> L93
        L93:
            r10 = move-exception
            if (r9 == 0) goto Lac
            boolean r9 = r7 instanceof java.util.concurrent.CancellationException
            if (r9 == 0) goto L9d
            r2 = r7
            java.util.concurrent.CancellationException r2 = (java.util.concurrent.CancellationException) r2
        L9d:
            if (r2 != 0) goto La9
            java.util.concurrent.CancellationException r2 = new java.util.concurrent.CancellationException
            java.lang.String r9 = "Channel was consumed, consumer had failed"
            r2.<init>(r9)
            r2.initCause(r7)
        La9:
            r8.a(r2)
        Lac:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: z3.s.d(z3.f, y3.o, boolean, j3.c):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object e(z3.e r5, o3.e r6, j3.c r7) throws java.lang.Throwable {
        /*
            b4.u r0 = a4.c.f64b
            boolean r1 = r7 instanceof z3.l
            if (r1 == 0) goto L15
            r1 = r7
            z3.l r1 = (z3.l) r1
            int r2 = r1.f4034k
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.f4034k = r2
            goto L1a
        L15:
            z3.l r1 = new z3.l
            r1.<init>(r7)
        L1a:
            java.lang.Object r7 = r1.f4033j
            int r2 = r1.f4034k
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 != r3) goto L31
            z3.c r5 = r1.f4032i
            p3.n r6 = r1.f4031h
            j3.i r1 = r1.f4030g
            o3.e r1 = (o3.e) r1
            r3.a.M(r7)     // Catch: a4.a -> L2f
            goto L68
        L2f:
            r7 = move-exception
            goto L64
        L31:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L39:
            r3.a.M(r7)
            p3.n r7 = new p3.n
            r7.<init>()
            r7.f2530d = r0
            z3.c r2 = new z3.c
            r2.<init>(r6, r7)
            r4 = r6
            j3.i r4 = (j3.i) r4     // Catch: a4.a -> L5f
            r1.f4030g = r4     // Catch: a4.a -> L5f
            r1.f4031h = r7     // Catch: a4.a -> L5f
            r1.f4032i = r2     // Catch: a4.a -> L5f
            r1.f4034k = r3     // Catch: a4.a -> L5f
            java.lang.Object r5 = r5.c(r2, r1)     // Catch: a4.a -> L5f
            i3.a r1 = i3.a.f1753d
            if (r5 != r1) goto L5c
            return r1
        L5c:
            r1 = r6
            r6 = r7
            goto L68
        L5f:
            r5 = move-exception
            r1 = r6
            r6 = r7
            r7 = r5
            r5 = r2
        L64:
            java.lang.Object r2 = r7.f54d
            if (r2 != r5) goto L81
        L68:
            java.lang.Object r5 = r6.f2530d
            if (r5 == r0) goto L6d
            return r5
        L6d:
            java.util.NoSuchElementException r5 = new java.util.NoSuchElementException
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "Expected at least one element matching the predicate "
            r6.<init>(r7)
            r6.append(r1)
            java.lang.String r6 = r6.toString()
            r5.<init>(r6)
            throw r5
        L81:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: z3.s.e(z3.e, o3.e, j3.c):java.lang.Object");
    }

    public static final p f(a1.d dVar, b4.c cVar, y yVar, Float f4) {
        y3.g.f3813c.getClass();
        y3.f fVar = y3.f.f3811a;
        d1 d1Var = new d1(17, dVar, h3.j.f1457d);
        b0 b0VarA = a(f4);
        h3.i iVar = (h3.i) d1Var.f335f;
        e eVar = (e) d1Var.f334e;
        w3.t tVar = yVar.equals(v.f4063a) ? w3.t.f3706d : w3.t.f3709g;
        n nVar = new n(yVar, eVar, b0VarA, f4, null);
        h3.i iVarD = w3.u.d(cVar.m(), iVar, true);
        d4.e eVar2 = w3.a0.f3649a;
        if (iVarD != eVar2 && iVarD.c(h3.e.f1456d) == null) {
            iVarD = iVarD.t(eVar2);
        }
        w3.a v0Var = tVar == w3.t.f3707e ? new v0(iVarD, nVar) : new a1(iVarD, true);
        v0Var.a0(tVar, v0Var, nVar);
        return new p(b0VarA);
    }
}
