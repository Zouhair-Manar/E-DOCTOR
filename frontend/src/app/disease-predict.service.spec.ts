import { TestBed } from '@angular/core/testing';

import { DiseasePredictService } from './disease-predict.service';

describe('DiseasePredictService', () => {
  let service: DiseasePredictService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(DiseasePredictService);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
