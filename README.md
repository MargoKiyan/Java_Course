# Лекція №13 «Внутрішній устрій JVM»

Java Course. **Студентка: Киян М., ПД-31.**

## Перелік прикладів

| Слайд | Приклад | Клас для запуску | Статус |
|---|---|---|---|
| 3 | [virtual_methods](src/listings/03_virtual_methods.txt) | `UniversityEvent` | виконано |
| 4 | [vtable_klass](src/listings/04_vtable_klass.txt) | `University` | виконано |
| 5 | [interface_methods](src/listings/05_interface_methods.txt) | `UniversityConference` | виконано |
| 6 | [invokespecial](src/listings/06_invokespecial.txt) | `UniversityApp` | виконано |
| 7 | [final_methods](src/listings/07_final_methods.txt) | `UniversityApp` | виконано |
| 8 | [reflection](src/listings/08_reflection.txt) | `ReflectionDemo` | виконано |
| 9 | [reflection_methodhandle](src/listings/09_reflection_methodhandle.txt) | `ReflectionOptimizedDemo` | виконано |
| 10 | [method_handle](src/listings/10_method_handle.txt) | `MethodHandleDemo` | виконано |
| 11 | [method_type](src/listings/11_method_type.txt) | `MethodTypeDemo` | виконано |
| 12 | [descriptor](src/listings/12_descriptor.txt) | `DescriptorDemo` | виконано |
| 13 | [private_access](src/listings/13_private_access.txt) | `PrivateAccessDemo` | виконано |
| 14 | [invokedynamic_callsite](src/listings/14_invokedynamic_callsite.txt) | `InvokeDynamicDemo` | виконано |
| 15 | [lambda_invokedynamic](src/listings/15_lambda_invokedynamic.txt) | `LambdaExample` | виконано |
| 16 | [string_concat](src/listings/16_string_concat.txt) | `StringConcatExample` | виконано |
| 17 | [compact_strings](src/listings/17_compact_strings.txt) | `CompactStringExample` | виконано |
| 18 | [nestmates](src/listings/18_nestmates.txt) | `Slide18Demo` | виконано |
| 19 | [atomic_integer](src/listings/19_atomic_integer.txt) | `Slide19Demo` | виконано |
| 20 | [cas](src/listings/20_cas.txt) | `Slide20Demo` | виконано |
| 21 | [varhandle_cas](src/listings/21_varhandle_cas.txt) | `Slide21Demo` | виконано |
| 22 | [varhandle_atomic](src/listings/22_varhandle_atomic.txt) | `Slide22Demo` | виконано |
| 23 | [hidden_class](src/listings/23_hidden_class.txt) | `Slide23Demo` | виконано |
| 24 | [amber_switch](src/listings/24_amber_switch.txt) | `Slide24Demo` | виконано |
| 25 | [panama_arena](src/listings/25_panama_arena.txt) | `Slide25Demo` | виконано |
| 26 | [jextract](src/listings/26_jextract.sh) | `jextract` | залежності відсутні |
| 26 | [png_reader](src/listings/26_png_reader.txt) | `PngReader` | залежності відсутні |
| 27 | [panama_allocator](src/listings/27_panama_allocator.txt) | `Slide27Demo` | виконано |
| 28 | [loom_start](src/listings/28_loom_start.txt) | `Slide28Demo` | виконано |
| 29 | [virtual_tasks](src/listings/29_virtual_tasks.txt) | `VirtualTasks` | виконано |
| 30 | [loom_builder](src/listings/30_loom_builder.txt) | `Slide30Demo` | виконано |
| 31 | [thread_factory](src/listings/31_thread_factory.txt) | `Slide31Demo` | виконано |
| 32 | [valhalla_record](src/listings/32_valhalla_record.txt) | `Slide32Demo` | виконано |
| 33 | [identity_comparison](src/listings/33_identity_comparison.txt) | `Slide33Demo` | виконано |

## Приклад результату через термінал

![terminal.jpg](src/screenshots/terminal.jpg)