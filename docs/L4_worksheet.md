# ใบงาน Lab L4 contract, test และ Test-Driven Development (TDD)

ใบงานนี้มีทุกโจทย์ของ Lab L4 และช่องที่ต้องเติม ช่องที่มีเฉลยในสไลด์ถัดไปเขียนเป็น `[[เติม n.k: ...]]` ช่องในไฟล์ Java ของ kit เขียนเป็น
`TODO n.k` ส่วน `<A>`, `<B>` และ `<...>` คือข้อมูลของนักศึกษาแต่ละคู่ ไม่มีเฉลย ทุกกล่องโค้ดในใบงานใช้ช่องว่างธรรมดา วางโค้ดจากใบงานหรือไฟล์ของ kit ก่อนถ้ามี
โค้ดที่มีเฉพาะในสไลด์เฉลยคัดลอกจากสไลด์ได้เมื่อเทียบหรือแก้ตามเฉลยหลังเขียนเองแล้ว ถ้า javac แจ้ง `illegal character: '\u00a0'` ให้ลบช่องว่างหน้าบรรทัดแล้วพิมพ์ใหม่
บรรทัดที่อยู่ระหว่าง `<!-- block ... -->` กับกล่องโค้ดถัดไปคือเนื้อหาของไฟล์หรือส่วนของไฟล์ที่ระบุ คัดลอกเฉพาะข้อความในกล่อง
เติมช่องในสำเนาใบงานนี้ของนักศึกษา ใบงานไม่ต้องส่ง สิ่งที่ส่งอยู่ในข้อ 9 (คำตอบที่ต้องอยู่ใน repository มีกล่องของตัวเอง เช่น l4-review.md และ docs/L4.md)
ตารางไฟล์ของ kit อยู่ใน `README_kit.md` คำสั่งวางไฟล์อยู่ในข้อ 0 วิธีคลิกใน IntelliJ IDEA และ GitHub กับวิธีแก้ปัญหาอยู่ท้ายใบงาน
ช่องที่ให้คาดก่อนรัน (3.4 ถึง 3.6, 4.1 ถึง 4.4, 5.1, 6.1 ถึง 6.3, 8.1 และ 8.2): เขียนผลที่คาดจาก contract หรือจากผลรันที่บรรยายแสดงไว้แล้ว
ก่อนรัน แล้วรันเพื่อยืนยันบนเครื่องของนักศึกษา ผลจริงเป็นสิ่งที่ตัดสิน ถ้าต่างจากที่คาด หาสาเหตุก่อนทำขั้นถัดไป ทุกขั้นที่มี commit
มีคำสั่ง commit พร้อมข้อความในกล่องคำสั่งของขั้นนั้น (ในใบงานนี้และบนสไลด์โจทย์)

## กติกา AI ของสัปดาห์นี้

กติกา AI (artificial intelligence) ของสัปดาห์นี้: นักศึกษาเขียน contract ของ method ด้วยตนเองและ commit ก่อน จากนั้นให้ผู้ช่วย AI ร่างรายการ test case จาก
contract ได้ และถามผู้ช่วย AI ให้อธิบายข้อความ failure ได้ เมื่อ
1. contract ถูก commit ก่อนร่างใด
2. prompt และร่างทั้งฉบับบันทึกไว้ใน docs/ai/
3. ตรวจทุกแถวของร่างกับ partition และค่าขอบ แล้วบันทึกแก้ ตัด เพิ่ม รวม 3 ข้อขึ้นไป (นับรวมทั้งสามแบบ)
4. test ของพฤติกรรมใหม่ต้องเห็น red ก่อน green ส่วน test ที่ผ่านทันทีเพราะโค้ดทำพฤติกรรมนั้นอยู่แล้ว ต้องระบุเหตุที่ผ่าน (ช่อง 3.6 และ 4.4)
   หรือแก้โค้ดชั่วคราวให้ test นั้นล้มครั้งหนึ่งแล้วคืน (โจทย์ 7 และงาน 10.1) กฎของ kata ที่ test ผ่านทันทีใช้ข้อนี้เช่นกัน (ข้อ 5)
5. เปิดเผยใน docs/L4.md ว่าใช้เครื่องมือใด ทำอะไร และตรวจอย่างไร

โค้ด test และโค้ด production นักศึกษาเป็นผู้เขียน ผู้ช่วยไม่ร่างให้ (การคัดลอกไฟล์จาก kit และกล่องจากใบงานตามที่โจทย์สั่งทำได้) ผู้ช่วยเริ่มร่างโค้ดได้ในกิจกรรมถัดไป ภายใต้กติกาของกิจกรรมนั้น ห้ามนำข้อมูลส่วนบุคคลหรือความลับ
เข้า prompt ใช้ผู้ช่วย AI ใดก็ได้ที่สถาบันอนุญาต นักศึกษาที่ไม่มีผู้ช่วยใช้ร่างจริงใน kit (`l4-testcases_sample.md`) แทนได้ ผู้สอนตรวจด้วยรายการเดียวกัน
ใบงานเรียกข้อเหล่านี้ว่า กติกาข้อ 1 ถึง 5

## 0 เตรียม

- [ ] Java Development Kit (JDK) 25 และ main ของ repository ผ่าน `./mvnw -B verify` ด้วย Tests run: 19 บนทั้งสองเครื่อง (คำสั่งในกล่องล่าง)
- [ ] pull request ของ Lab L3 merge แล้ว ไม่มี branch ค้าง นักศึกษา A (ผู้ที่รหัสนักศึกษาน้อยกว่า ตาม Lab L2) และนักศึกษา B เป็น collaborator ของ repository
- [ ] ดาวน์โหลด L4_lab-kit.zip จากหน้าแรกของเว็บรายวิชา แล้วแตกไฟล์ L4_lab-kit.zip ไว้ที่ `~/Downloads` จะได้โฟลเดอร์ `~/Downloads/L4_lab-kit` บนทั้งสองเครื่อง อย่าวางโฟลเดอร์ของ kit ใน repository
- [ ] ผู้ช่วย AI ที่สถาบันอนุญาตเข้าสู่ระบบแล้วบนเครื่องของนักศึกษา A หรือใช้ร่างใน kit
- [ ] อ่าน MIT 6.005 Reading 6 และ Pressman บทที่ 19 มาแล้ว กระดาษ 1 แผ่นสำหรับตาราง partition

บรรทัดแรกของ `java -version` ต้องมี `version "25` (Oracle JDK พิมพ์ java version ส่วน Temurin และ OpenJDK พิมพ์ openjdk version)

```bash
java -version
git switch main
./mvnw -B verify
```

### ไฟล์ของ kit

ตารางไฟล์ของ kit และตำแหน่งที่วางแต่ละไฟล์อยู่ใน `README_kit.md`
แต่ละไฟล์เข้า repository ด้วยคำสั่งเดียวในโจทย์ที่ใช้ ไม่วางพร้อมกันตอนเริ่ม: ถ้ามี `ReleasePolicyTest.java` ก่อนโจทย์ 3a contract จะไม่ได้
commit ก่อน test และถ้ามี `StringCalculatorTest.java` ก่อนโจทย์ 5a test ทั้งโครงการจะ compile ไม่ผ่าน เพราะยังไม่มี `StringCalculator`
ถ้าแตก kit ไว้ที่อื่น ให้แก้ไข path ในคำสั่ง หรือใช้วิธีคลิกในหัวข้อวิธีคลิกท้ายใบงาน

```bash
cp ~/Downloads/L4_lab-kit/ReleasePolicy.java src/main/java/th/ac/cdti/rottenpotatoes/domain/          # โจทย์ 1
mkdir -p docs/ai
cp ~/Downloads/L4_lab-kit/l4-testcases_sample.md docs/ai/l4-testcases.md                                 # โจทย์ 2b เฉพาะเมื่อไม่มีผู้ช่วย
cp ~/Downloads/L4_lab-kit/ReleasePolicyTest.java src/test/java/th/ac/cdti/rottenpotatoes/domain/        # โจทย์ 3a
mkdir -p src/test/java/th/ac/cdti/rottenpotatoes/kata
cp ~/Downloads/L4_lab-kit/StringCalculatorTest.java src/test/java/th/ac/cdti/rottenpotatoes/kata/       # โจทย์ 5a
mkdir -p src/main/java/th/ac/cdti/rottenpotatoes/kata                                                   # โจทย์ 5a ก่อนวางกล่อง 5.0
```

ไฟล์และส่วนของไฟล์ที่สร้างใน IntelliJ จากกล่องในใบงาน: `docs/ai/l4-prompt.txt` (ข้อ 2.2), header ของ `docs/ai/l4-testcases.md` (ข้อ 2.3
เมื่อใช้ผู้ช่วย AI), `docs/ai/l4-review.md` (ข้อ 2.4), test ค่าขอบใน `MovieTest.java` (ข้อ 4.1), Javadoc ของ `Movie.java` (ข้อ 4.2),
`StringCalculator.java` (ข้อ 5.0, Javadoc ของ add ข้อ 5.7 และ import ข้อ 5.8 เมื่อใช้ add ของเฉลย), Assignment (ข้อ 10.1, 10.2 และ `docs/L4.md` ข้อ 10.4) บรรทัดเดียวใน `pom.xml` แก้ตามสไลด์เตรียม
การแก้ไข contract, body ของ `ReleasePolicy`, `if` ของ `Movie`, body ของ `add` และ glass-box test นักศึกษาเป็นผู้เขียนตามสไลด์โจทย์ แล้วเทียบกับสไลด์เฉลย
ก่อนโจทย์ 6 บรรทัด return ของ `requiresRating` ต้องตรงกับเฉลยโจทย์ 3b (`return !releaseDate.isBefore(MPAA_START);`) เพราะโจทย์ 6 ฝัง bug ในบรรทัดนั้น

### ช่องที่ต้องเติม

- ในใบงาน: `[[เติม n.k: ...]]` แทนทั้งวงเล็บด้วยคำตอบ ส่วน `<A>`, `<B>` และ `<...>` อื่นคือข้อมูลของนักศึกษาแต่ละคู่
- ใน `ReleasePolicy.java`: บรรทัด `   * TODO 1.k: ...` แทนทั้งบรรทัดด้วย tag ของ Javadoc หนึ่งบรรทัด ขึ้นต้นด้วย `   * @` เหมือนบรรทัด @param ที่ให้ไว้
- ใน `ReleasePolicyTest.java`: บรรทัด `org.junit.jupiter.api.Assertions.fail("TODO 3.k ...");` แทนทั้งบรรทัดด้วย assertion ย่อหน้า 4 ช่อง
- ใน `StringCalculatorTest.java`: บรรทัด `// TODO 5.k ...` (และบรรทัด `//` ที่ต่อท้าย TODO 5.6) แทนด้วย test หนึ่งข้อแบบ `emptyStringIsZero`
  ตามลำดับ TODO
- ตรวจว่าไม่เหลือช่อง: IntelliJ เมนู Edit, Find, Find in Files ค้นคำว่า `TODO` และ `[[เติม` ใน docs และ src ต้องไม่พบ

### ข้อควรรู้

- พิมพ์หรือคัดลอกเฉพาะข้อความหลัง `$ ` ในกล่องดำของสไลด์ อย่าคัดลอกบรรทัดผลลัพธ์ บรรทัดที่ขึ้นต้นด้วย `#` คือคำอธิบาย ไม่ต้องพิมพ์
- บน Windows พิมพ์ `.\mvnw.cmd` แทน `./mvnw` ทุกครั้ง คำสั่งที่มี `&&` ให้แยกเป็นสองคำสั่ง หรือใช้หน้าต่าง Commit ของ IntelliJ
- `pom.xml` แก้ไขบรรทัดเดียว: ใน execution ที่มี `<id>coverage-gate</id>` เปลี่ยน `<haltOnFailure>false</haltOnFailure>` เป็น `true` แล้วเลือกไอคอน
  Sync Maven Changes ตั้งแต่ L4 build ล้มเมื่อ line coverage ต่ำกว่า 0.60 แม้ไม่มี test ใดแดง
- บรรทัด `Prompt:` ใน header ของ `l4-testcases_sample.md` ชี้ไปที่ข้อ 2.2 ของใบงาน ร่างนี้ตอบ contract ของรายวิชาในเฉลยโจทย์ 1
  ไม่ใช่ contract ที่นักศึกษาเขียน จึงตรวจเทียบ contract ทั้งสองฉบับ เลขบรรทัดในเฉลยการตรวจคือเลขบรรทัดของไฟล์นี้ (คำตอบของผู้ช่วยเริ่มที่บรรทัด 5)

## 1 โจทย์ 1: contract ของ ReleasePolicy

กฎของลูกค้า (ตัวอย่างของรายวิชา จาก Fox & Patterson, 2021, หน้า 127 รูป 5.2):
"ภาพยนตร์ที่ออกฉายตั้งแต่ 1 พฤศจิกายน 1968 ต้องมี rating ภาพยนตร์ก่อนวันนั้นไม่ต้องมี และต้องออกฉายปี 1930 ขึ้นไป"
ค่าคงที่ `MPAA_START` ของ `ReleasePolicy` คือวันที่ MPAA เริ่มให้ rating (MPAA ย่อจาก Motion Picture Association of America)

คัดลอก `ReleasePolicy.java` ของ kit (คำสั่งในสไลด์โจทย์ 1) แล้วแทนบรรทัด `TODO 1.k` แต่ละบรรทัดด้วย tag ของ Javadoc หนึ่งบรรทัด
ไม่เปิดผู้ช่วยให้เขียนแทน ก่อนเติม ตอบสามคำถามกับ navigator:
1. เมื่อ argument ถูกต้อง method สัญญาว่าคืนอะไร (`@return`)
2. method ปฏิเสธ argument ใด ด้วย exception ใด (`@throws`)
3. parameter ใดรับ null ได้และหมายถึงอะไร และกฎข้อใดไม่ใช่เรื่องของ class นี้ (`@param` และ Javadoc ของ class)

| ส่วนของ contract | ใน MIT 6.005 | ใน Javadoc |
|---|---|---|
| precondition | requires: ภาระของผู้เรียก ใช้เมื่อการตรวจแพงเกินไป | `@param` และสิ่งที่ห้ามโดยปริยาย เช่น null |
| postcondition | effects: ภาระของผู้เขียน method | `@return` และ `@throws` |
| null | ห้ามโดยปริยายในทุก parameter ถ้ายอมต้องเขียนไว้ | `@param` ของ parameter ที่รับ null |

body ของสอง method ใน kit คือ stub: ตรวจ null ตาม `@throws` แล้ว `return false; // stub` ยังไม่ต้องแก้ไขจนถึงโจทย์ 3b
รันต้องได้ Tests run: 19 แล้ว commit ไฟล์นี้ไฟล์เดียวก่อน test ใดและก่อนร่างใด (กติกาข้อ 1):

```bash
./mvnw -B test
git add src/main && git commit -m "docs: ReleasePolicy contract, written before any test"
```

## 2 โจทย์ 2a ถึง 2d: รายการ test case จาก contract

### โจทย์ 2a: partition และค่าขอบจาก contract

2.1 ตาราง partition และค่าขอบ เติมด้วยตนเองก่อนอ่านร่าง

| ส่วน | คำตอบ |
|---|---|
| partition ของ releaseDate | ก่อน 1 พฤศจิกายน 1968 และตั้งแต่ 1 พฤศจิกายน 1968 เป็นต้นไป และ null|        
| partition ของ rating |rating เป็น null และ rating มีค่า |
| ค่าขอบ boundary value (BV) ของ releaseDate |1968-10-31 และ 1968-11-01|
| ค่ากลางของ partition หลังวันขอบ | 1997-12-20|

ผลของ isAllowed ในแต่ละช่องตาม `@return` ที่นักศึกษาเขียน (ถ้า contract ไม่ระบุ เขียนว่า ไม่ได้สัญญา):

| releaseDate | ไม่มี rating | มี rating |
|---|---|---|
| ก่อนวันขอบ 1 พฤศจิกายน 1968| true | true |
| ตั้งแต่วันขอบ 1 พฤศจิกายน 1968|ไม่ได้สัญญา|true |
| null |NullPointerException|NullPointerException|

ขั้นนี้ไม่มี commit

### โจทย์ 2b: ให้ผู้ช่วยร่างรายการ test case

2.2 prompt: สร้าง `docs/ai/l4-prompt.txt` จากกล่องล่างทั้งกล่อง ข้อความใต้ `--- contract ---` คือ contract ของรายวิชาในเฉลยโจทย์ 1
ซึ่งเป็นสิ่งที่ร่างของ kit ได้รับ ถ้าถ้อยคำที่นักศึกษาเขียนต่างไป ให้แทนส่วนนั้นในไฟล์ด้วย Javadoc ของ class และสอง method ที่นักศึกษาเขียน
(ไม่มี body) ไฟล์นี้จึงเป็นกล่อง 2.2 กับ contract ของนักศึกษาเสมอ ทั้งเมื่อมีผู้ช่วยและเมื่อไม่มี เมื่อมีผู้ช่วย วางทั้งไฟล์ในแชตใหม่และส่งครั้งเดียว
ห้ามนำข้อมูลส่วนบุคคลหรือความลับเข้า prompt prompt นี้ดัดแปลงจากรูปแบบใน
Anthropic (2026) หน้า 16 (แหล่งนี้เป็นแนวปฏิบัติของ Anthropic ไม่ใช่งานวิจัย)

<!-- block 2.2 docs/ai/l4-prompt.txt -->
````text
Read the contract below (Javadoc of a Java class with two static methods) and design black-box test cases for it.
1. List the test cases for the two methods as a table with the columns: id, method, input, expected result,
   and the equivalence partition or boundary value that the case covers.
2. Say which equivalence partitions and which boundary values you used, for each method.
3. List every case that the contract does not decide, and every assumption you made that is not in the contract.
Do not write test code and do not write an implementation. Keep to what the contract says.
--- contract ---
# Contract: ReleasePolicy (Rotten Potatoes)

Written by the pair before any test. Rating is the enum G, PG, PG-13, R, NC-17.

```java
/**
 * The release rules of Rotten Potatoes that depend on the release date.
 *
 * <p>A rating is required for every movie released on or after 1 November 1968, the day the MPAA
 * rating system started. Movies released before that day may be shown without a rating. The other
 * release rule, release year 1930 or later, belongs to {@link Movie} and is not repeated here.
 *
 * <p>This class has no state; all methods are pure functions of their arguments.
 */
public final class ReleasePolicy {

  /** First day on which a rating is required. */
  public static final LocalDate MPAA_START = LocalDate.of(1968, 11, 1);

  /**
   * Tells whether a movie released on this date must carry a rating.
   *
   * @param releaseDate the release date of the movie
   * @return true if and only if {@code releaseDate} is on or after 1 November 1968
   * @throws NullPointerException if {@code releaseDate} is null
   */
  public static boolean requiresRating(LocalDate releaseDate);

  /**
   * Tells whether a movie with this release date and rating satisfies the policy.
   *
   * @param releaseDate the release date of the movie
   * @param rating the rating, or null when the movie has none
   * @return true if {@code rating} is present, or if no rating is required on {@code releaseDate}
   * @throws NullPointerException if {@code releaseDate} is null
   */
  public static boolean isAllowed(LocalDate releaseDate, Rating rating);
}
```
````

2.3 เมื่อใช้ผู้ช่วย AI: สร้าง `docs/ai/l4-testcases.md` พิมพ์สามบรรทัดแรกตามกล่องล่าง แล้ววางคำตอบทั้งหมดของผู้ช่วยแทนบรรทัดสุดท้าย
ตามที่ได้ ไม่แก้ไขแม้แต่บรรทัดเดียว เมื่อไม่มีผู้ช่วย สร้าง `docs/ai/l4-prompt.txt` ตามข้อ 2.2 (กับ contract ของนักศึกษา) โดยไม่ส่ง แล้วใช้คำสั่งในสไลด์โจทย์ 2b ซึ่งคัดลอก `l4-testcases_sample.md` ของ kit ทั้งไฟล์ ยังไม่ commit จนจบโจทย์ 2c

<!-- block 2.3 docs/ai/l4-testcases.md (header) -->
```text
Tool: <ชื่อและรุ่นของผู้ช่วยตามที่หน้าจอแสดง>
Date: <วันที่ เช่น 2026-12-01>
Prompt: docs/ai/l4-prompt.txt

<วางคำตอบทั้งหมดของผู้ช่วยตรงนี้ ตามที่ได้ ไม่แก้>
```

รหัสในร่างของ kit (`l4-testcases_sample.md`): TC คือ test case (TC-01 ถึง TC-27 ในส่วนที่ 1) และ BV คือ boundary value หรือค่าขอบ ซึ่งร่างไม่ได้เขียนคำเต็ม
start คือวันเริ่มของกฎ 1968-11-01 (MPAA_START) เช่น BV on start คือค่าขอบที่วันนั้นพอดี และ before-start date คือวันก่อนวันนั้น
ส่วนที่ 2 ของร่างนิยามรหัสที่เหลือ: RP1 ถึง RP3 (บรรทัด 41 ถึง 43) คือ partition ของวันที่ใน requiresRating, DP1 ถึง DP3 (บรรทัด 49 ถึง 51) คือ partition ของวันที่ใน isAllowed
และ RT1, RT2 (บรรทัด 53 และ 54) คือ partition ของ rating: RT1 ไม่มี rating, RT2 มี rating ส่วน × คือไขว้สอง partition เช่น DP2×RT1 (บรรทัด 55) คือวันตั้งแต่ 1 พฤศจิกายน 1968 ที่ไม่มี rating
ร่างจากผู้ช่วยของนักศึกษาอาจตั้งรหัสต่างไป ให้หาคำนิยามในร่างนั้นก่อนตรวจ

### โจทย์ 2c: ตรวจร่างทุกแถว

2.4 ตรวจร่างทุกแถวกับตารางข้อ 2.1 ด้วยสี่คำถาม แล้วเติมกล่องล่างเป็น `docs/ai/l4-review.md` บันทึกแก้ ตัด เพิ่ม รวม 3 ข้อขึ้นไป
(คัดลอกแถวเพิ่มได้) แถวที่ตัดสินว่า แก้ contract แล้วเก็บ (เช่น TC-14 ในเฉลย) นับเป็น แก้ หนึ่งแถวใน Counts ไม่นับเป็นเก็บอีก นักศึกษาเขียนทุกแถวด้วยตนเอง ผู้ช่วยไม่เติมตารางนี้ เพราะการตรวจคือการตัดสินของคน
แถวที่ตรวจ: test case ทุกแถวของส่วนที่ 1 ของร่าง ทุกข้อของส่วนที่ 3 (กรณีที่ contract ไม่ตัดสิน และสมมติฐาน) และบรรทัดของส่วนที่ 2
ที่ร่างเพิ่มค่าหรือเหตุผลของตนเอง (เช่น ค่าขอบ ค่าสุดขั้ว ผลของแต่ละช่อง) ไม่นับหัวข้อ บรรทัดว่าง และบรรทัดที่เพียงทวน partition
ของ contract หนึ่งแถวของตารางคือหนึ่งบรรทัดเหล่านี้ แถวที่นักศึกษาเพิ่มด้วยตนเองนับเป็น เพิ่ม และ Counts นับคำตัดสินทุกแถวของตาราง
1. แถวนี้อยู่ partition ใด ซ้ำกับแถวอื่นหรือไม่
2. ผลที่คาดมาจากข้อความใดของ contract ถ้า contract ไม่ได้สัญญา ร่างคาดเดาหรือไม่ และระบุไว้หรือไม่
3. ค่านี้เป็นค่าขอบของ contract หรือเป็นเพียงค่าสุดขั้วของชนิดข้อมูล
4. ข้อที่ร่างระบุว่า contract ไม่ตัดสิน เป็นเรื่องของ class นี้หรือไม่ และมีกรณีที่ร่างไม่ได้ระบุหรือไม่

<!-- block 2.4 docs/ai/l4-review.md -->
```markdown
# Review of docs/ai/l4-testcases.md
Reviewers: <GitHub username ของนักศึกษา A> and <GitHub username ของนักศึกษา B>. Checked against the contract in ReleasePolicy.java, its partitions and boundary values (worksheet 2.1).

| บรรทัดในร่าง | ปัญหา | ตัดสิน: แก้ ตัด เพิ่ม หรือเก็บ |
|---|---|---|
| [[เติม 2.5: เลขบรรทัดและข้อความที่ยกจากร่าง]] | [[เติม 2.6: ผิดอย่างไร หรือถูกเพราะอะไร]] | [[เติม 2.7: แก้เป็นอะไร ตัด เพิ่ม หรือเก็บ]] |

Kept: [[เติม 2.8: สิ่งที่ร่างทำถูกหนึ่งข้อ และเพราะอะไร]]
Counts: แก้ <n> ตัด <n> เพิ่ม <n> เก็บ <n>
Contract changed: [[เติม 2.9: บรรทัดของ contract ที่แก้เพราะการตรวจ หรือ none]]
```

แล้ว commit สามไฟล์ใน `docs/ai/` (prompt ร่าง และการตรวจ):

```bash
git add docs/ai && git commit -m "docs: assistant test-case draft and our review"
```

### โจทย์ 2d: แก้ไข contract ก่อนเขียน test

ถ้า `@return` ของ isAllowed ไม่ได้สัญญากรณี false (ตารางผลของ isAllowed ในโจทย์ 2a) แก้ `@return` ให้สัญญาทั้งกรณี true และ false ตามบรรทัด
Contract changed แล้วรัน `./mvnw -B verify` และ commit แยกจาก commit ของการตรวจ ถ้าสัญญาไว้แล้ว ไม่มี commit นี้ และบรรทัด Contract changed เขียนว่า none
Checkstyle ของ template รับบรรทัดยาวไม่เกิน 100 ตัวอักษร ถ้า `@return` ที่แก้ยาวเกิน ให้ขึ้นบรรทัดใหม่ บรรทัดต่อขึ้นต้นด้วย `   *` (ตรงกับบรรทัดอื่น)
แล้วเว้นวรรค 5 ช่องก่อนข้อความ แบบบรรทัดต่อของ `@throws` ในกล่อง 4.2b verify ต้องได้ `You have 0 Checkstyle violations.`

```bash
./mvnw -B verify
git add src/main && git commit -m "docs: isAllowed promises the false cases too"
```

## 3 โจทย์ 3a และ 3b: test จาก contract แล้ว red แล้ว green

### โจทย์ 3a: test จาก contract จนเห็น red

ก่อนเริ่ม ต้องมี commit ของโจทย์ 2c และ 2d แล้ว (การตรวจ และการแก้ไข contract) จากนั้นคัดลอก `ReleasePolicyTest.java` ของ kit
test สองข้อแรกให้ไว้เป็นแบบ แทนบรรทัด `org.junit.jupiter.api.Assertions.fail("TODO 3.k ...");` ทั้งบรรทัดด้วย assertion ของแถวที่เก็บไว้

| TODO | แถวที่เก็บไว้ในข้อ 2.4 | ใช้ได้จาก AssertJ |
|---|---|---|
| 3.1 | มี rating ทั้งในวันขอบและวันก่อนขอบ | `assertThat(...).isTrue();` |
| 3.2 | ไม่มี rating ในวันขอบ (ข้อที่ contract เพิ่งสัญญา) | `assertThat(...)`, `.as("unrated movie released on %s", MPAA_START)`, `.isFalse();` |
| 3.3 | releaseDate เป็น null แต่มี rating | `assertThatThrownBy(() -> ...)`, `.isInstanceOf(...);` |

TODO 3.3 ใช้รูปแบบเดียวกับตัวอย่างบนสไลด์ null ใน contract ของบรรยาย โดยเรียก `isAllowed` กับ null และ rating ที่มีค่า
ตรวจเฉพาะชนิดของ exception: `@throws` สัญญาว่า throw NullPointerException แต่ไม่ได้สัญญาข้อความ การตรวจข้อความจึงเกิน contract
(ครึ่งแรกของ test ที่ให้ไว้ใน kit ตรวจเฉพาะชนิดเช่นกัน)

ก่อนรัน `./mvnw -B test` เขียนผลที่คาด (body ยังเป็น stub):
- Tests run: [[เติม 3.4]] Failures: [[เติม 3.4]]
- test ที่แดงคือ [[เติม 3.5]] เพราะ [[เติม 3.5]]
- test ที่ผ่านทั้งที่ยังเป็น stub คือ [[เติม 3.6]] เพราะ [[เติม 3.6]]

รันให้เห็น red แล้ว commit red:

```bash
./mvnw -B test
git add src/test && git commit -m "test: ReleasePolicy boundary tests from the contract (red)"
```

### โจทย์ 3b: โค้ดตาม contract จน green

แทน `return false; // stub` ทั้งสองบรรทัด (บรรทัด 31 และ 45 ของเฉลย หรือ 31 และ 44 ถ้า `@return` ของ isAllowed เป็นบรรทัดเดียว) ด้วยโค้ดที่ทำตาม `@return` อย่าลบบรรทัด
`Objects.requireNonNull` รันจน green แล้ว commit:

```bash
./mvnw -B test
git add src/main && git commit -m "feat: ReleasePolicy by contract"
```

## 4 โจทย์ 4a และ 4b: Movie ถาม ReleasePolicy

### โจทย์ 4a: test ค่าขอบของ Movie จนเห็น red

4.1 วางกล่องล่างใต้บรรทัด 29 ของ `src/test/java/th/ac/cdti/rottenpotatoes/domain/MovieTest.java` (`}` ที่ปิด `rejectsReleaseBefore1930`)
กล่องขึ้นต้นด้วยบรรทัดว่าง ค่าขอบของกฎปี 1930 คือสิ่งที่การตรวจร่างส่งมาให้ Movie

<!-- block 4.1 MovieTest.java, insert after line 29 -->
```java

  @Test
  void acceptsReleaseOn1Jan1930() {
    Movie movie = new Movie("All Quiet on the Western Front", Rating.PG, "",
        LocalDate.of(1930, 1, 1));
    assertThat(movie.releaseDate()).isEqualTo(LocalDate.of(1930, 1, 1));
  }

  @Test
  void rejectsReleaseOn31Dec1929() {
    assertThatThrownBy(() -> new Movie("Blackmail", Rating.PG, "", LocalDate.of(1929, 12, 31)))
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessageContaining("1930");
  }

  @Test
  void ratingMayBeMissingBefore1Nov1968() {
    Movie movie = new Movie("Psycho", null, "", LocalDate.of(1968, 10, 31));
    assertThat(movie.rating()).isNull();
  }

  @Test
  void ratingIsRequiredFrom1Nov1968() {
    assertThatThrownBy(() -> new Movie("Bullitt", null, "", LocalDate.of(1968, 11, 1)))
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessageContaining("rating");
  }
```

ก่อนรัน เขียนผลที่คาด: test ที่จะแดงคือ [[เติม 4.1]] แต่ละข้อเป็น Failure หรือ Error [[เติม 4.2]] เพราะบรรทัดใดของ Movie [[เติม 4.3]]
test ที่ผ่านทันทีและเพราะอะไร [[เติม 4.4]]
รันให้เห็น red แล้ว commit red:

```bash
./mvnw -B test
git add src/test && git commit -m "test: Movie boundary values of both release rules (red)"
```

### โจทย์ 4b: Movie ถาม ReleasePolicy จน green

4.2 หลัง commit red แก้ไข `src/main/java/th/ac/cdti/rottenpotatoes/domain/Movie.java`: กล่องแรกแทน Javadoc บรรทัดเดียวเหนือ `public record Movie`
(บรรทัด 6) กล่องที่สองแทน Javadoc บรรทัดเดียวเหนือ `public Movie {` แล้วเขียน compact constructor ด้วยตนเอง: ลบบรรทัด
`Objects.requireNonNull(rating, "rating");` แล้ววาง `if` ใต้ `}` ที่ปิดกฎปี 1930 กฎเรื่อง rating ต้องมาจาก `ReleasePolicy.isAllowed`:
ถ้าได้ false ให้ throw `IllegalArgumentException` ข้อความของ exception คือ `"rating is required for movies released on or after "`
ต่อด้วย `ReleasePolicy.MPAA_START` รันจน green แล้ว commit ด้วยคำสั่งใต้กล่อง 4.2b

<!-- block 4.2a Movie.java, replaces line 6 -->
```java
/**
 * A movie in the catalog. Immutable.
 *
 * <p>Rep invariant: title is non-null, non-blank and has no leading or trailing spaces; releaseDate
 * is non-null and its year is 1930 or later; rating is non-null whenever
 * {@link ReleasePolicy#requiresRating(LocalDate)} holds for releaseDate; description is non-null.
 * The compact constructor establishes the invariant and the record keeps it, because every field is
 * final and of an immutable type.
 */
```

<!-- block 4.2b Movie.java, replaces the one-line Javadoc above "public Movie {" -->
```java
  /**
   * Validates and normalises the fields before the record is created.
   *
   * @throws NullPointerException if title or releaseDate is null
   * @throws IllegalArgumentException if title is blank, the release year is before 1930, or the
   *     rating is missing for a movie released on or after 1 November 1968
   */
```

```bash
./mvnw -B test
git add src/main && git commit -m "feat: Movie delegates the rating rule to ReleasePolicy"
```

## 5 โจทย์ 5a ถึง 5c: kata ของ string calculator โดยนักศึกษา B

kata คือแบบฝึกสั้นที่ทำซ้ำเพื่อซ้อมวงจร TDD ใน Lab L4 คือ `StringCalculator` ใน package `kata`: `add` คืนผลบวกของตัวเลขในข้อความ (คั่นด้วย comma หรือขึ้นบรรทัดใหม่)
ทุกกฎเห็น red ก่อนแล้ว commit ถ้า test ของกฎใดผ่านทันทีเพราะโค้ดของกฎก่อนทั่วไปกว่ากฎ ใช้กติกาข้อ 4: ระบุเหตุในคำถาม 2 ของข้อ 10.5
หรือแก้โค้ดชั่วคราวให้ล้มครั้งหนึ่งแล้วคืน แล้ว commit กฎนั้น ไม่ต้องย้อนแก้ commit ก่อน หกกฎและข้อความ commit ของแต่ละกฎ:

| กฎ | input | ผลที่คาด | ข้อความ commit หลัง green |
|---|---|---|---|
| 1 | `""` | 0 | `kata: empty string returns 0` |
| 2 | `"1"` | 1 | `kata: a single number returns itself` |
| 3 | `"1,2"` | 3 | `kata: two comma-separated numbers are summed` |
| 4 | `"1,2,3,4"` | 10 | `kata: any count of numbers is summed` |
| 5 | `"1\n2,3"` | 6 (ขึ้นบรรทัดใหม่เป็นตัวแบ่งด้วย) | `kata: newline accepted as a separator` |
| 6 | `"1,-2,-3"` | IllegalArgumentException ข้อความ `negatives not allowed: -2, -3` | `kata: negatives rejected with a message listing them` |

### โจทย์ 5a: ส่งต่อให้นักศึกษา B และกฎที่ 1

นักศึกษา A push branch นักศึกษา B fetch และ switch แล้วรันต้องได้ Tests run: 28 จากนั้นนักศึกษา B คัดลอก `StringCalculatorTest.java` ของ kit
(คำสั่งในสไลด์โจทย์ 5a) นักศึกษา B เป็น driver จนจบ Lab

5.0 กฎที่ 1: test ให้ไว้ใน kit แล้ว รันครั้งแรกจะ compile ไม่ผ่านเพราะยังไม่มี class นั่นคือ red ของกฎที่ 1 สร้าง package `kata` ใต้
`src/main/java/th/ac/cdti/rottenpotatoes` ด้วย `mkdir -p src/main/java/th/ac/cdti/rottenpotatoes/kata` (คำสั่งในสไลด์โจทย์ 5a)
หรือคลิกขวา package `th.ac.cdti.rottenpotatoes` ใน `src/main/java` เลือก New, Package แล้วสร้างไฟล์จากกล่องล่าง

<!-- block 5.0 src/main/java/th/ac/cdti/rottenpotatoes/kata/StringCalculator.java (rule 1) -->
```java
package th.ac.cdti.rottenpotatoes.kata;

/** String calculator kata: sums the numbers in a string separated by commas or newlines. */
public final class StringCalculator {

  private StringCalculator() {}

  /** Returns 0 for the empty string. */
  public static int add(String numbers) {
    return 0;
  }
}
```

รันจน green แล้ว commit ด้วยข้อความของกฎที่ 1

### โจทย์ 5b: กฎที่ 2

หนึ่งกฎหนึ่งรอบ: แทน TODO ถัดไป (และบรรทัดต่อท้ายของ TODO นั้น) ด้วย test หนึ่งข้อแบบ `emptyStringIsZero` คือ `@Test`, `void <ชื่อใน TODO>() {`,
assertion และ `}` รันให้แดง เขียนโค้ดที่ง่ายที่สุดที่ทำให้ test ทั้งหมดผ่าน รันให้ green แล้ว refactor ถ้าควร (เปลี่ยนโครงสร้างโดยพฤติกรรมเดิม
แล้วรันให้ยัง green) จากนั้น commit ด้วยคำสั่งล่าง โดยใช้ข้อความ
ของกฎจากตาราง ไม่เขียนโค้ดล่วงหน้า (Fox & Patterson, 2021, หน้า 239)

```bash
./mvnw -B test
git add src && git commit -m "<ข้อความของกฎ>"
```

### โจทย์ 5c: กฎที่ 3 ถึง 6 ด้วยจังหวะเดิม

ทำกฎที่ 3, 4, 5 และ 6 ตามลำดับ กฎละหนึ่งรอบด้วยจังหวะเดียวกับโจทย์ 5b หนึ่งกฎหนึ่ง commit

ก่อนรัน test ของแต่ละกฎ เขียนว่าคาดว่าจะแดงเป็น Error หรือ Failure แล้วเทียบกับผลจริง: กฎที่แดงเป็น Error ในโค้ดที่นักศึกษาเขียน [[เติม 5.1]] เพราะ [[เติม 5.1]]
ในเฉลย โค้ดของกฎที่ 3 บวกเฉพาะเมื่อแยกด้วย comma ได้สองส่วน test ของกฎที่ 4 จึงยังแดง ถ้าโค้ดของกฎที่ 3 บวกทุกส่วน test ของกฎที่ 4 ผ่านทันที (ข้อ 5)

5.7 เมื่อกฎที่ 6 green แล้ว ก่อน commit กฎที่ 6: แทน Javadoc ของ add (บรรทัด `/**` ถึง `*/` เหนือ `public static int add`) ด้วยกล่องล่าง
ซึ่งเป็น contract ของ add ที่ตอนนี้รู้พฤติกรรมครบแล้ว import และ body ของ add คงตามที่นักศึกษาเขียน แล้วรันอีกครั้งก่อน commit

<!-- block 5.7 StringCalculator.java, the Javadoc of add (lines 12 to 21 of the answer's file) -->
```java
  /**
   * Sums the numbers in {@code numbers}.
   *
   * @param numbers zero or more integers separated by a comma or a newline
   * @return 0 for the empty string, otherwise the sum of all numbers
   * @throws NullPointerException if {@code numbers} is null
   * @throws IllegalArgumentException if any number is negative; the message lists every negative
   *     number, for example {@code "negatives not allowed: -2, -3"}
   * @throws NumberFormatException if a token is not an integer
   */
```

5.8 add ของนักศึกษาต่างจากเฉลยได้ถ้า test ทั้ง 34 ผ่าน ถ้าเลือกใช้ add ของเฉลย (สไลด์เฉลยโจทย์ 5c (ต่อ)) แทนของตนเอง ต้องมี import
ของกล่องล่างใต้บรรทัด `package` โดยมีบรรทัดว่างก่อนและหลัง ตัวเลข coverage ของ StringCalculator ในโจทย์ 7 ขึ้นกับรูปของ add

<!-- block 5.8 StringCalculator.java, lines 3 to 5 (the imports of the add on the answer slide) -->
```java
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
```

## 6 โจทย์ 6: ฝัง bug ที่ขอบ

ถ้า return ของ `requiresRating` ต่างจากเฉลยโจทย์ 3b ให้แก้เป็น `return !releaseDate.isBefore(MPAA_START);` ก่อน
แล้วใน return นั้นเปลี่ยนเงื่อนไข `!releaseDate.isBefore(MPAA_START)` เป็น `releaseDate.isAfter(MPAA_START)` (ในเฉลยคือบรรทัด 31 ของ `ReleasePolicy.java`)
ก่อนรัน `./mvnw -B test` เขียนผลที่คาด: test ที่จะแดง [[เติม 6.1]] วันที่ที่ข้อความ failure ระบุ [[เติม 6.2]] test ที่ใช้ 31 ตุลาคม 1968 จะแดงหรือไม่ [[เติม 6.3]]
รันแล้วคัดลอกข้อความตั้งแต่ `[ERROR] Failures:` ถึงบรรทัด `Tests run:` จาก Terminal ไปวางในไฟล์นอก repository เช่น `~/bug.txt` (ใช้ใน docs/L4.md)
คืนไฟล์ด้วย `git checkout -- src/main/java/th/ac/cdti/rottenpotatoes/domain/ReleasePolicy.java` (คำสั่งในสไลด์โจทย์ 6) หรือ Rollback ห้าม commit bug ถ้าถามผู้ช่วยให้อธิบาย failure ให้คาดด้วยตนเองก่อน และให้ผลของการรันเป็นสิ่งที่ตัดสิน

## 7 โจทย์ 7: coverage จาก JaCoCo และ glass-box test (กล่องขาว)

เปิดรายงานหลัง `./mvnw -B verify`: บน macOS `open target/site/jacoco/index.html` บน Windows และ Linux เปิดไฟล์เดียวกันในเบราว์เซอร์
หรือใน IntelliJ ตามหัวข้อวิธีคลิก (เปิดรายงาน) หน้าแรกของ `target/site/jacoco/index.html` (ภาพในสไลด์โจทย์ 7) ระบุได้เฉพาะว่า package ใดมีกิ่งที่พลาด คอลัมน์ Missed Branches แสดงจำนวนกิ่ง
ที่ไม่ถูกรัน ชี้เมาส์ที่แถบเพื่อแสดงตัวเลข ส่วน lines covered ของแต่ละแถว คือคอลัมน์ Lines ลบคอลัมน์ Missed คู่หลัง (ที่อยู่ทางซ้ายของ Lines) คอลัมน์ Cxty (cyclomatic complexity) และ Missed
ที่อยู่ทางซ้ายของ Cxty ไม่ใช้ในโจทย์นี้ คอลัมน์ Cov. (coverage) คือร้อยละที่ถูกรัน และ n/a (not applicable) คือ package ที่ไม่มีกิ่งให้วัด
บันทึกแถว Total ไว้สำหรับตาราง JaCoCo ของ docs/L4.md
ค้นหาเฉพาะใน class ที่ Lab นี้เขียน (ReleasePolicy, StringCalculator, Movie) Moviegoer ของ L2 ไม่ใช่ของโจทย์นี้
ทางคลิก: หน้าแรกเลือก `th.ac.cdti.rottenpotatoes.domain` แล้ว `Movie` แล้วชื่อ constructor `Movie(String, Rating, String, LocalDate)` จะไปที่บรรทัดใน `Movie.java`
ก่อนเพิ่ม test ใหม่ (ตาราง JaCoCo ของ docs/L4.md เป็นของสถานะก่อนเพิ่ม glass-box test): บันทึกตัวเลขของแต่ละ class (ReleasePolicy, StringCalculator, Movie) และ Total ไว้สำหรับตาราง JaCoCo ของ docs/L4.md ในรูป covered/ทั้งหมด
เช่น 5/5: บรรทัดคือ Lines ลบ Missed คู่หลัง กิ่งคือจำนวนกิ่งลบที่พลาดใน Missed Branches (เช่น 1 of 8 คือ 7/8)
ตัวเลขของ ReleasePolicy และ Movie ไม่ขึ้นกับ add ส่วน StringCalculator และแถว Total ขึ้นกับรูปของ add ที่นักศึกษาเขียนในโจทย์ 5
ตัวเลขบนสไลด์เฉลยเป็นของ add ในเฉลย

บรรทัดสีเหลืองที่มีกิ่งที่ไม่มี test ใดรัน: class [[เติม 7.1]] บรรทัด [[เติม 7.1]] ค่าที่ test ต้องส่ง [[เติม 7.2]]
test ใหม่วางเหนือ `}` สุดท้ายของไฟล์ test ของ class นั้น เว้นบรรทัดว่างก่อน `@Test` กติกาข้อ 4: test นี้ผ่านทันทีเพราะพฤติกรรม
มีอยู่แล้ว ให้ทำให้แดงครั้งหนึ่ง: ลบบรรทัดสีเหลืองนั้นชั่วคราว รัน `./mvnw -B test` แล้วคืนไฟล์ด้วย `git checkout -- <ไฟล์>` ก่อน verify
หลังคืนไฟล์และ verify ผ่าน commit test ใหม่:

```bash
git add src/test && git commit -m "test: null description becomes empty"
```

ข้อความ commit ในกล่องเป็นของ test ในเฉลย ถ้า test ของนักศึกษาตรวจสิ่งอื่น ให้เขียนสิ่งที่ test นั้นตรวจหลัง `test: `

## 8 โจทย์ 8: pull request ที่นักศึกษาอีกคน review

ชื่อ pull request: `ReleasePolicy by contract and string-calculator kata` คำอธิบายใช้กล่องล่าง คงไว้เฉพาะบรรทัดใต้ AI used for ที่ตรงกับงานของนักศึกษา

<!-- block 8 pull request description -->
```markdown
## What
ReleasePolicy by contract (Javadoc first, reviewed against a test-case draft),
boundary tests, Movie delegates the rating rule, string-calculator kata,
glass-box test for Movie, JaCoCo gate on
## How tested
./mvnw -B verify on B's machine: Tests run: 35, Failures: 0, Errors: 0
## AI used for
test-case list draft only (docs/ai/l4-testcases.md), every row reviewed in docs/ai/l4-review.md
(or: none, lab kit draft)
```

นักศึกษา A review: อ่าน ReleasePolicy.java, ReleasePolicyTest.java และ StringCalculator.java ในแท็บ Files changed ถามอย่างน้อย 1 ข้อบนบรรทัดของ diff
แล้ว Approve ไม่มีใคร merge งานของตนเองโดยไม่มีคน review และห้าม merge ขณะ checks ยังแดง

ก่อน review เขียนคำตอบที่คาด: ถ้าลบ `Objects.requireNonNull` ของ isAllowed test ที่ล้มคือ [[เติม 8.1]] (ใช้เป็นคำถาม review ได้ ไม่ต้องลบโค้ดจริง)
ก่อน merge เขียนลำดับที่คาด: commit ทุกตัวที่นักศึกษา A สร้างใน branch story/4-release-policy (ก่อนส่งต่อในโจทย์ 5a) บน main จากเก่าไปใหม่ [[เติม 8.2]] เมื่อ merge แบบ Create a merge commit
(ปุ่ม Merge pull request) ซึ่งคง commit ทุกตัวไว้ ไม่ใช้ Squash and merge เพราะรวมเป็น commit เดียว

## 9 สิ่งที่ต้องส่งและสิ่งที่ผู้สอนตรวจ

merge pull request ทั้งสี่รายการแล้ว main ต้องมี Tests run: 42 badge เขียว และ gate เปิดอยู่ นักศึกษา A ส่ง URL (Uniform Resource Locator) ของ repository ของนักศึกษาแต่ละคู่ที่สร้างใน Lab L2
นักศึกษาแต่ละคู่ส่ง 1 ครั้ง ผู้สอนตรวจเป็นงานรายคู่ งานที่ใช้ร่างของ kit ตรวจด้วยรายการเดียวกับงานที่ใช้ผู้ช่วย AI ผู้สอนสุ่มตรวจประวัติ commit ประมาณ 20%

| ตรวจ | ต้องเห็น |
|---|---|
| ส่ง | นักศึกษา A ส่ง URL ของ repository ที่สร้างใน Lab L2 นักศึกษาแต่ละคู่ส่ง 1 ครั้ง |
| pull request | ทั้งสี่รายการมี Approve จากนักศึกษาอีกคน merge เมื่อ checks เขียว |
| main | GitHub Actions เขียว, Tests run: 42 ทั้งสองเครื่อง, 0 Checkstyle violations, pom.xml มี haltOnFailure true กับ 0.60 |
| ประวัติ commit | contract ก่อนร่าง, แก้ไข contract ก่อน test ถ้าทำโจทย์ 2d, red ก่อน green, kata 6 commit, checkRep ที่ commit test แดงก่อน |
| docs/ai | prompt และร่างทั้งฉบับ, l4-review.md บันทึกแก้ ตัด เพิ่ม รวม 3 ข้อขึ้นไป |
| docs/L4.md | AI used for, kata log, failure, บรรทัด gate, ตาราง JaCoCo และ reflection ครบ |

commit แก้ไข contract ของโจทย์ 2d มีเฉพาะเมื่อ `@return` แรกของ isAllowed ไม่สัญญากรณี false

นักศึกษาทั้งสองคนต้องอธิบายได้: contract ของ requiresRating เหตุที่ isAllowed ตรวจ null ด้วยตนเอง และ test ที่ตรวจพบ bug ที่ฝัง

## 10 Assignment

10.1 test ค่าขอบแบบตาราง (นักศึกษา B บน branch `story/4-parameterized-boundaries` จาก main หลัง merge โจทย์ 8)

<!-- block 10.1a ReleasePolicyTest.java, insert after line 8 -->
```java
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
```

<!-- block 10.1b ReleasePolicyTest.java, insert before the last } -->
```java

  /** The same boundary, one row per partition: the day before, the boundary day, well after. */
  @ParameterizedTest(name = "released {0} -> rating required: {1}")
  @CsvSource({
      "1968-10-31, false",
      "1968-11-01, true",
      "1997-12-20, true"
  })
  void requiresRatingAtTheBoundary(LocalDate releaseDate, boolean expected) {
    assertThat(ReleasePolicy.requiresRating(releaseDate)).isEqualTo(expected);
  }
```

<!-- block 10.1c MovieTest.java, insert after line 4 -->
```java
import static org.assertj.core.api.Assertions.catchThrowable;
```

<!-- block 10.1d MovieTest.java, insert after line 8 (import org.junit.jupiter.api.Test;) -->
```java
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
```

<!-- block 10.1e MovieTest.java, insert before the last } -->
```java

  /** Release-year boundary of Movie as a table: the exception a release date causes, or null. */
  @ParameterizedTest(name = "released {0} -> {1}")
  @CsvSource(delimiter = '|', value = {
      "1929-12-31 | java.lang.IllegalArgumentException: release year must be 1930 or later",
      "1930-01-01 | null",
      "1930-12-31 | null"
  })
  void releaseYearBoundary(LocalDate releaseDate, String outcome) {
    Throwable thrown = catchThrowable(() -> new Movie("Boundary", Rating.G, "", releaseDate));
    assertThat(String.valueOf(thrown)).isEqualTo(outcome);
  }
```

หลังวาง 10.1a และ 10.1b ต้องได้ Tests run: 38 หลังวางครบต้องได้ 41 กติกาข้อ 4: แก้ไขแถว `"1968-11-01, true",` เป็น `"1968-11-01, false",`
ชั่วคราว รันให้เห็น Failures: 1 แล้วแก้ไขกลับ ตาราง `releaseYearBoundary` ของ MovieTest (กล่อง 10.1e ซึ่ง `catchThrowable` เก็บ exception
ที่เกิดไว้เป็นค่า หรือได้ null เมื่อไม่เกิด และ `@CsvSource(delimiter = '|', ...)` ให้ `|` คั่นสองค่าของแต่ละแถวแทน comma) ผ่านทันทีเพราะ Movie มีกฎปี 1930 อยู่แล้ว เป็นค่าขอบเดิมของโจทย์ 4a ในรูปตาราง กติกาข้อ 4
จึงระบุเหตุไว้แทนการทำให้แดง จากนั้น `./mvnw -B verify` แล้ว commit ด้วยข้อความ `test: boundary values as parameterized tests`
push แล้วเปิด pull request ชื่อ `Boundary values as parameterized tests` ให้นักศึกษา A review

10.2 checkRep ของ MovieCatalog (นักศึกษา A บน branch `story/4-catalog-checkrep` จาก main หลัง merge งาน 10.1) test ก่อน checkRep
checkRep ตรวจ rep invariant ของ MovieCatalog (ไม่มีชื่อเรื่องซ้ำเมื่อไม่แยกตัวพิมพ์) ท้าย constructor

<!-- block 10.2a MovieCatalogTest.java, insert after line 3 -->
```java
import static org.assertj.core.api.Assertions.assertThatThrownBy;
```

<!-- block 10.2b MovieCatalogTest.java, insert before the last } -->
```java

  @Test
  void rejectsDuplicateTitlesIgnoringCase() {
    List<Movie> twice = List.of(
        new Movie("Aladdin", Rating.G, "", LocalDate.of(1992, 11, 25)),
        new Movie("ALADDIN", Rating.G, "", LocalDate.of(2019, 5, 24)));
    assertThatThrownBy(() -> new MovieCatalog(twice))
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessage("duplicate title: ALADDIN");

    List<Movie> twiceAsFindByTitleSeesIt = List.of(
        new Movie("\u0130nception", Rating.PG13, "", LocalDate.of(2010, 7, 16)), // dotted capital I
        new Movie("inception", Rating.PG13, "", LocalDate.of(2010, 7, 16)));
    assertThatThrownBy(() -> new MovieCatalog(twiceAsFindByTitleSeesIt))
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessage("duplicate title: inception");
  }
```

รันต้องได้ Tests run: 42, Failures: 1 แล้ว commit red ด้วยข้อความ `test: catalog rejects duplicate titles as findByTitle sees them (red)`
จากนั้นแทนบรรทัด 1 ถึง 15 ของ MovieCatalog.java (`package` ถึง `}` ที่ปิด constructor) ด้วยกล่องล่าง ส่วนที่เหลือของไฟล์ไม่เปลี่ยน
Javadoc ในกล่องเขียน Abstraction function (ข้อมูลใน field หมายถึงค่าใดในมุมของผู้ใช้ class) และ Rep invariant (เงื่อนไขที่ข้อมูลภายในหรือ rep ต้องจริงเสมอ)

<!-- block 10.2c MovieCatalog.java, replaces lines 1 to 15 -->
```java
package th.ac.cdti.rottenpotatoes.domain;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.TreeSet;

/**
 * Read-only view over a list of movies, with the queries the web pages will need.
 *
 * <p>Abstraction function: AF(movies) = the set of movies in the catalog, in the order given.
 *
 * <p>Rep invariant: movies is non-null, contains no null, and no two movies share a title when
 * compared ignoring case with {@link String#equalsIgnoreCase(String)} (so that
 * {@link #findByTitle(String)}, which compares the same way, has at most one answer).
 */
public final class MovieCatalog {

  private final List<Movie> movies;

  /**
   * Keeps an immutable copy, so later changes to the caller's list do not leak in.
   *
   * @param movies the movies to show
   * @throws NullPointerException if movies is null or contains null
   * @throws IllegalArgumentException if two movies share a title, ignoring case
   */
  public MovieCatalog(List<Movie> movies) {
    this.movies = List.copyOf(movies);
    checkRep();
  }

  /**
   * Asserts the rep invariant; called at the end of every constructor. It compares titles as
   * {@link #findByTitle(String)} does, character by character and independent of the locale.
   */
  private void checkRep() {
    Set<String> seen = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);
    for (Movie movie : movies) {
      if (!seen.add(movie.title())) {
        throw new IllegalArgumentException("duplicate title: " + movie.title());
      }
    }
  }
```

รันต้องได้ 42 เขียว `./mvnw -B verify` ได้ 0 Checkstyle violations แล้ว commit ด้วยข้อความ
`feat: MovieCatalog checks its rep invariant (no duplicate titles)` push แล้วเปิด pull request ชื่อ `MovieCatalog checks its rep invariant` ให้นักศึกษา B review
checkRep เทียบชื่อด้วย `String.CASE_INSENSITIVE_ORDER` แบบเดียวกับ `findByTitle` (`equalsIgnoreCase`) ไม่ใช่ `toLowerCase()` ที่ผลขึ้นกับภาษาที่ตั้งไว้ในเครื่อง

10.3 gate ที่ 0.99 (นักศึกษา A บน main หลัง merge งาน 10.2 ไม่ commit): minimum ใน pom.xml เป็น 0.99 ชั่วคราวให้เห็น build ล้ม แล้วคืน 0.60
แก้ไข `<minimum>0.60</minimum>` เป็น `0.99` รัน
`./mvnw -B verify` คัดลอกบรรทัด `Rule violated ...` และ `BUILD FAILURE` ไว้ แล้วคืนด้วย `git checkout -- pom.xml` และรัน verify อีกครั้งต้องผ่าน

10.4 docs/L4.md (นักศึกษา B บน branch `docs/l4` จาก main หลัง merge งาน 10.2 และหลังการทดลองของคำถาม 3 ในข้อ 10.5): นักศึกษา B ใช้ข้อความ failure ของโจทย์ 6 ที่บันทึกไว้
ส่วนนักศึกษา A ส่งบรรทัด gate ของงาน 10.3 ให้นักศึกษา B ก่อน
วางผลของ `git log --oneline -- src/main/java/th/ac/cdti/rottenpotatoes/kata src/test/java/th/ac/cdti/rottenpotatoes/kata` (สองโฟลเดอร์ เพื่อให้ commit ของกฎที่แก้เฉพาะ test อยู่ด้วย ได้ 6 บรรทัด)
ระหว่างบรรทัด `~~~` ของหัวข้อ kata แก้ไขทุกส่วนในวงเล็บมุม
commit ด้วยข้อความ `docs: L4 passport` push แล้วเปิด pull request ชื่อ `L4 passport` ให้นักศึกษา A review แล้วนักศึกษา B merge
ทั้งสองเครื่อง pull main และ verify ได้ test 42 ข้อ

<!-- block 10.4 docs/L4.md -->
```markdown
# L4 passport
- นักศึกษา: <GitHub username ของนักศึกษา A> และ <GitHub username ของนักศึกษา B> (ชื่อจริงส่งให้ผู้สอนเท่านั้น ไม่เขียนใน repository)
- repository: https://github.com/<ผู้ใช้ GitHub ของ A>/rottenpotatoes-pair-<รหัส A>-<รหัส B>
- pull request story/4-release-policy: <URL> (review โดยนักศึกษา A)
- pull request story/4-parameterized-boundaries: <URL> (review โดยนักศึกษา A)
- pull request story/4-catalog-checkrep: <URL> (review โดยนักศึกษา B)

## AI used for
- tool: <ชื่อและรุ่นของผู้ช่วย หรือ none: ใช้ร่างของ lab kit>
- prompt: docs/ai/l4-prompt.txt  ร่าง: docs/ai/l4-testcases.md
- การตรวจ: docs/ai/l4-review.md  แก้ <n> ตัด <n> เพิ่ม <n> เก็บ <n>
- วิธีตรวจ: <เทียบทุกแถวกับ partition และค่าขอบของ contract>
- contract ที่แก้ไขเพราะการตรวจ: <บรรทัดที่แก้ไข หรือ none>
- สิ่งที่ถามผู้ช่วยให้อธิบาย: <เช่น ข้อความ failure ของโจทย์ 6 หรือ none>
- contract, test และโค้ด production: นักศึกษาเป็นผู้เขียน ผู้ช่วยไม่ร่างให้

## kata commit log (git log --oneline -- src/main/java/th/ac/cdti/rottenpotatoes/kata src/test/java/th/ac/cdti/rottenpotatoes/kata)
~~~
<วาง 6 บรรทัด>
~~~

## bug ที่ฝัง (โจทย์ 6)
- บรรทัดที่เปลี่ยน: <บรรทัด return ที่แก้ไข>
- ข้อความที่ test รายงาน:
~~~
<วางจากไฟล์ที่บันทึกไว้ในโจทย์ 6>
~~~

## gate ที่ 0.99 (Assignment 10.3)
~~~
<วางบรรทัด Rule violated และบรรทัด BUILD จาก Terminal>
~~~

## JaCoCo (โจทย์ 7 ก่อนเพิ่ม glass-box test)
| class | lines covered | branches covered |
|---|---|---|
| ReleasePolicy | ... | ... |
| StringCalculator | ... | ... |
| Movie | ... | ... |
| ทั้ง bundle | ... | ... |

## reflection
1. ...
2. ...
3. ...
```

คำสั่งของงาน 10.1 ถึง 10.4 รวมไว้ที่เดียว (ทุกงานที่มี branch เปิด pull request ให้นักศึกษาอีกคน review continuous integration (CI) ต้องเขียว
ก่อน merge แล้วทั้งสองเครื่อง pull main):

```bash
# งาน 10.1 (นักศึกษา B) หลัง merge โจทย์ 8
git switch main
git pull
git switch -c story/4-parameterized-boundaries
# วางกล่อง 10.1a ถึง 10.1e แล้ว ./mvnw -B test ได้ 41 ทำให้แถวหนึ่งแดงครั้งหนึ่งแล้วแก้ไขกลับ แล้ว ./mvnw -B verify
git add src/test && git commit -m "test: boundary values as parameterized tests"
git push -u origin story/4-parameterized-boundaries
# งาน 10.2 (นักศึกษา A) หลัง merge งาน 10.1
git switch main
git pull
git switch -c story/4-catalog-checkrep
# วางกล่อง 10.2a และ 10.2b แล้ว ./mvnw -B test ได้ 42 Failures: 1
git add src/test && git commit -m "test: catalog rejects duplicate titles as findByTitle sees them (red)"
# วางกล่อง 10.2c แล้ว ./mvnw -B test ได้ 42 และ ./mvnw -B verify
git add src/main && git commit -m "feat: MovieCatalog checks its rep invariant (no duplicate titles)"
git push -u origin story/4-catalog-checkrep
# งาน 10.3 (นักศึกษา A) บน main หลัง merge งาน 10.2 ไม่ commit
git switch main
git pull
# แก้ไข <minimum>0.60</minimum> เป็น 0.99 แล้ว
./mvnw -B verify
git checkout -- pom.xml
./mvnw -B verify
# งาน 10.4 (นักศึกษา B) หลัง merge งาน 10.2 และหลังการทดลองของคำถาม 3 (ข้อ 10.5)
git switch main
git pull
git switch -c docs/l4
git log --oneline -- src/main/java/th/ac/cdti/rottenpotatoes/kata src/test/java/th/ac/cdti/rottenpotatoes/kata
# สร้าง docs/L4.md จากกล่อง 10.4 ของใบงานแล้ว
git add docs/L4.md && git commit -m "docs: L4 passport"
git push -u origin docs/l4
```

10.5 คำถามท้ายไฟล์ docs/L4.md สามข้อ (ใต้หัวข้อ reflection ข้อละ 2 ถึง 3 ประโยค)
1. ข้อความ failure ใดใน Lab นี้ที่อ่านแล้วระบุสาเหตุได้ทันที และข้อความใดที่ต้องเปิด source จึงเข้าใจ เพราะเหตุใด
2. ขั้นใดของ kata ที่เขียน implementation ทั่วไปเกินไป จนทำให้ test ถัดไปเขียวทันทีโดยไม่ผ่านแดง จะปรับขั้นตอนอย่างไร
3. coverage ของ ReleasePolicy เป็น 100% ทั้งบรรทัดและกิ่ง หากลบ assertion ออกจาก test ทั้งหมด coverage จะเปลี่ยนหรือไม่ และผลนี้มีความหมายอย่างไรต่อ gate 60%

ก่อนตอบข้อ 3 นักศึกษา B ทดลองบน branch ชั่วคราวที่สร้างจาก main หลัง merge งาน 10.1 และ 10.2 และก่อนเริ่มงาน 10.4 (คำตอบอยู่ใน docs/L4.md ของงาน 10.4): ใน ReleasePolicyTest.java แทน assertion ทุกรายการด้วยการเรียก method เท่านั้น เช่น
`ReleasePolicy.requiresRating(MPAA_START);` (รวมใน requiresRatingAtTheBoundary) และลบ test nullReleaseDateIsRejected ทั้ง method
เพราะไม่มี assertThatThrownBy แล้ว exception จะทำให้ test เป็น Error จากนั้นรันเฉพาะ class นี้ ซึ่งสร้างรายงาน JaCoCo ด้วย แล้วตรวจสอบแถว
ReleasePolicy ในรายงาน (เฉพาะ ReleasePolicyTest ไม่มี MovieTest มาช่วยรันโค้ด) ต้องได้ Tests run: 7
คำสั่งมี `clean` เพราะ clean ลบโฟลเดอร์ target รวมทั้งข้อมูล coverage ของการรันครั้งก่อน (`target/jacoco.exec`)
ถ้าไม่มี clean รายงานจะรวมผลของ test ทุก class จากการรันครั้งก่อน

`git branch -d` ในบรรทัดสุดท้ายลบ branch ชั่วคราวนั้นเมื่อทดลองเสร็จ

```bash
# คำถาม 3 (นักศึกษา B) หลัง merge งาน 10.1 และ 10.2 ก่อนงาน 10.4 ไม่ commit
git switch main
git pull
git switch -c try/no-assertions
# แทน assertion ใน ReleasePolicyTest.java และลบ nullReleaseDateIsRejected แล้ว
./mvnw -B clean test -Dtest=ReleasePolicyTest
git checkout -- .
git switch main
git branch -d try/no-assertions
```

## วิธีคลิกใน IntelliJ IDEA และ GitHub

| ขั้น | วิธีคลิก |
|---|---|
| branch (เตรียม) | widget ชื่อ branch บนหัวหน้าต่าง เลือก main แล้ว Checkout, Git แล้ว Pull, widget อีกครั้ง New Branch พิมพ์ `story/4-release-policy` เลือก checkbox Checkout branch แล้ว Create |
| class ใหม่ | คลิกขวา package เลือก New, Java Class (หน้าต่าง Add File to Git เลือก Cancel) ลบบรรทัดที่ IntelliJ สร้าง แล้ววางทั้งไฟล์จาก kit หรือใบงาน |
| ไฟล์ใหม่ | คลิกขวาโฟลเดอร์ เลือก New, File (พิมพ์ path ที่มี / ได้ เช่น `docs/ai/l4-review.md`) |
| commit | หน้าต่าง Commit แถบซ้าย เลือกเฉพาะไฟล์ของ commit นั้น พิมพ์ข้อความตามสไลด์ แล้วเลือก Commit (ยังไม่ Push) |
| คืนไฟล์ | หน้าต่าง Commit คลิกขวาไฟล์ เลือก Rollback (Ctrl+Alt+Z) |
| push (โจทย์ 5a) | Git, Push แล้วเลือก Push ครั้งแรกของ branch IntelliJ ตั้ง upstream ให้โดยอัตโนมัติ |
| นักศึกษา B ดึง branch (โจทย์ 5a) | widget ชื่อ branch เลือกไอคอน Fetch ใน Remote Branches เลือก `origin/story/4-release-policy` แล้ว Checkout |
| เปิดรายงาน (โจทย์ 7) | แท็บ Project เปิด `target/site/jacoco` คลิกขวา `index.html` เลือก Open in Browser |
| pull request (โจทย์ 8) | แถบเหลือง had recent pushes เลือก Compare & pull request ตรวจว่า base เป็น main ระบุ title และคำอธิบายจากใบงานข้อ 8 แล้ว Create pull request |
| review (โจทย์ 8) | นักศึกษา A แท็บ Files changed เลือกไอคอน comment ที่บรรทัด พิมพ์ความเห็น Start a review แล้ว Review changes, Approve, Submit review |
| merge (โจทย์ 8) | เมื่อ All checks have passed นักศึกษา B เลือก Merge pull request (Create a merge commit), Confirm merge, Delete branch แล้วทั้งสองเครื่อง Checkout main และ Pull |

## วิธีแก้ปัญหา

| อาการ | สาเหตุ | วิธีแก้ไข |
|---|---|---|
| BUILD FAILURE และ `Rule violated for bundle rottenpotatoes: lines covered ratio is ...` ทั้งที่ไม่มี test แดง | coverage ต่ำกว่า minimum ของ gate | เพิ่ม test ให้โค้ดที่ไม่มี test ไม่ใช่ลดตัวเลขใน `pom.xml` |
| `nullReleaseDateIsRejected:52 Expecting code to raise a throwable.` หลังโจทย์ 3b | ลบ `Objects.requireNonNull` ของ `isAllowed` ไปพร้อมบรรทัด return | เพิ่มบรรทัดนั้นกลับ แทนเฉพาะบรรทัด `return false; // stub` |
| `ratingIsRequiredOn1Nov1968` แดงหลังเขียนโค้ดจริง | ใช้ `isAfter` แทน `!isBefore` | on or after คือ `!isBefore` |
| `NullPointerException: rating` หลังโจทย์ 4b | ยังไม่ลบ `Objects.requireNonNull(rating, "rating");` ใน `Movie` | ลบบรรทัดนั้นแล้ววาง `if` ตามเฉลยโจทย์ 4b |
| test ทั้งโครงการ compile ไม่ผ่าน `cannot find symbol ... StringCalculator` ก่อนโจทย์ 5a | วาง `StringCalculatorTest.java` เร็วเกินไป | ลบไฟล์นั้นออกจนถึงโจทย์ 5a |
| ข้อความ `TODO 3.1` หรือ `TODO 3.3` ในผลการรัน | ยังมีช่องใน `ReleasePolicyTest.java` ที่ไม่ได้เติม | เติมทุกบรรทัด `fail("TODO 3.k ...")` |
| test ของกฎใดของ kata เขียวทันทีไม่ผ่าน red (เช่นกฎที่ 4) | loop หรือ stream ที่ทั่วไปกว่ากฎ เช่นบวกทุกส่วนของ split ตั้งแต่กฎที่ 3 | กติกาข้อ 4: ระบุเหตุในคำถาม 2 ของข้อ 10.5 หรือแก้โค้ดชั่วคราวให้ล้มครั้งหนึ่ง แล้ว commit กฎนั้น ไม่ต้องย้อน |
| `cannot find symbol ... hasMessageContainingIgnoringCase` | AssertJ ไม่มี method นี้บน throwable assert | ใช้ `hasMessage` หรือ `hasMessageContaining` |
| `illegal character: '\u00a0'` | ช่องว่างหน้าบรรทัดเป็น no-break space ที่ติดมากับการคัดลอก | ลบช่องว่างหน้าบรรทัดแล้วพิมพ์ใหม่ หรือวางจาก kit หรือใบงานถ้ามี |
| `MissingJavadocType` | class สาธารณะไม่มี Javadoc | วาง Javadoc ของ class ตามใบงานหรือไฟล์ของ kit |
| `EmptyLineSeparator` | ไม่มีบรรทัดว่างคั่นระหว่าง member | เว้นบรรทัดว่างหนึ่งบรรทัด |
| `JavadocParagraph` หรือ `RequireEmptyLineBeforeBlockTagGroup` | ไม่มีบรรทัด ` *` ว่างก่อน `<p>` หรือก่อน `@throws` | วาง Javadoc ของ Movie จากใบงานข้อ 4.2 |
| `CustomImportOrder` | Alt+Enter วาง import static ไว้ท้าย | import static ก่อน บรรทัดว่าง แล้ว import อื่น ตามไฟล์ของ kit |
| `AbbreviationAsWordInName` | ชื่อ method มีตัวพิมพ์ใหญ่ติดกันเกินหนึ่งตัว เช่น `newlineIsASeparatorToo` | ใช้ชื่อใน TODO (`newlineSeparatesNumbersToo`) |
| `No such file or directory` (PowerShell: `Cannot find path`) เมื่อ cp จาก kit | โฟลเดอร์ของ kit ซ้อนกันหนึ่งชั้น (`~/Downloads/L4_lab-kit/L4_lab-kit`) เพราะ zip มีโฟลเดอร์ L4_lab-kit อยู่แล้ว | ย้ายโฟลเดอร์ L4_lab-kit ด้านในขึ้นมาไว้ที่ `~/Downloads` บน Windows ให้ตรวจช่องปลายทางของ Extract All ซึ่งอาจเสนอโฟลเดอร์ L4_lab-kit เพิ่มอีกชั้น |
| `mkdir : An item with the specified name ... already exists.` บน Windows (PowerShell) | โฟลเดอร์นั้นมีอยู่แล้ว เช่น `docs/ai` ซึ่งมีตั้งแต่ Lab L3 | ไม่ต้องแก้ไข ทำคำสั่งถัดไปได้ |
| `The token '&&' is not a valid statement separator in this version.` บน Windows | Windows PowerShell 5.1 ไม่รับ `&&` | พิมพ์เป็นสองคำสั่ง เช่น `git add src/main` แล้ว `git commit -m "..."` |
| push แล้วแสดง `has no upstream branch` | push ครั้งแรกโดยไม่มี -u | `git push -u origin <ชื่อ branch>` |
| push ถูกปฏิเสธ `rejected (fetch first)` | นักศึกษาอีกคน push ขึ้น branch เดียวกันก่อน | `git pull --no-rebase --no-edit` แล้ว `git push` หรือหน้าต่าง Push Rejected เลือก Merge |
| ไม่มีบัญชีผู้ช่วย หรือเข้าใช้ไม่ได้ | ยังไม่ได้รับสิทธิ์ หรือเครือข่ายปิด | ใช้ `l4-testcases_sample.md` ตามคำสั่งของโจทย์ 2b |
| ผู้ช่วยเขียนโค้ด test มาด้วยทั้งที่ prompt สั่งห้าม | ผู้ช่วยไม่ทำตามข้อจำกัด | คงไว้ในร่างตามที่ได้ บันทึกในการตรวจว่าตัด และไม่ใช้โค้ดนั้น |
| นักศึกษา B ได้ Tests run: 19 แทน 28 ในโจทย์ 5a | นักศึกษา B ยังอยู่บน main | ตรวจด้วยคำสั่งล่าง ต้องพิมพ์ `story/4-release-policy` ถ้าไม่ใช่ ให้ `git switch story/4-release-policy` |
| `LineLength: Line is longer than 100 characters (found 110).` ใน verify (โจทย์ 2d) | บรรทัดของ Javadoc ยาวเกิน 100 ตัวอักษร | ขึ้นบรรทัดใหม่ บรรทัดต่อขึ้นต้นด้วย `   *` แล้วเว้นวรรค 5 ช่อง ตามข้อ 2d |
| `JavadocTagContinuationIndentation: Line continuation have incorrect indentation level, expected level should be 4.` | บรรทัดต่อของ tag เยื้องไม่ถึง 4 ช่อง | เว้นวรรค 5 ช่องหลัง `*` |
| `cannot find symbol` กับ `symbol:   class List`, `symbol:   variable Arrays` หรือ `symbol:   variable Collectors` หลังใช้ add ของเฉลย | ยังไม่มี import ที่ add นั้นใช้ | วางกล่อง 5.8 ใต้บรรทัด `package` |
| `You have 1 Checkstyle violation.` (หรือมากกว่า) แต่ BUILD SUCCESS | template ตั้ง `<failOnViolation>false</failOnViolation>` Checkstyle จึงไม่ทำให้ build ล้ม | แก้ไขจนได้ `You have 0 Checkstyle violations.` ก่อน merge |

```bash
git branch --show-current
```

ลำดับ commit ผิด (แก้ไขได้เฉพาะก่อน push ถ้า push แล้ว ห้ามแก้ไขประวัติ ให้เขียนใน `docs/L4.md` ว่าเกิดอะไรขึ้น):

```bash
# test กับ contract อยู่ใน commit เดียวกัน หรือ red กับ green อยู่ใน commit เดียวกัน
git reset --soft HEAD~1
git restore --staged src
# จากนั้น commit ใหม่แยกตามไฟล์ตามลำดับในสไลด์เฉลย
```
